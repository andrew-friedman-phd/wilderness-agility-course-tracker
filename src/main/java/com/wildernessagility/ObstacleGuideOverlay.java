package com.wildernessagility;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.util.List;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.Perspective;
import net.runelite.api.TileObject;
import net.runelite.api.coords.LocalPoint;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.outline.ModelOutlineRenderer;

public class ObstacleGuideOverlay extends Overlay
{
	private static final Color HIGHLIGHT_COLOR = Color.GREEN;
	private static final int OUTLINE_WIDTH = 3;
	private static final int OUTLINE_FEATHER = 2;
	private static final long FLASH_PERIOD_MILLIS = 800;
	private static final int FILL_ALPHA = 70;

	private final WildernessAgilityPlugin plugin;
	private final WildernessAgilityConfig config;
	private final ModelOutlineRenderer modelOutlineRenderer;
	private final Client client;

	@Inject
	private ObstacleGuideOverlay(WildernessAgilityPlugin plugin, WildernessAgilityConfig config,
		ModelOutlineRenderer modelOutlineRenderer, Client client)
	{
		this.plugin = plugin;
		this.config = config;
		this.modelOutlineRenderer = modelOutlineRenderer;
		this.client = client;
		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.ABOVE_SCENE);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (!config.showObstacleGuide() || !plugin.isInTargetArea())
		{
			return null;
		}

		List<TileObject> targets = plugin.getCurrentObstacleObjects();
		if (targets.isEmpty())
		{
			return null;
		}

		// ModelOutlineRenderer dispatches correctly across every TileObject subtype (GameObject,
		// GroundObject, WallObject, DecorativeObject) - unlike TileObject.getClickbox(), which was
		// tried first but only rendered reliably for plain GameObjects (the pipe), never for the
		// other obstacles (Ground/Wall/DecorativeObject instances).
		Color outlineColor = flash(HIGHLIGHT_COLOR);
		Color fillColor = new Color(HIGHLIGHT_COLOR.getRed(), HIGHLIGHT_COLOR.getGreen(), HIGHLIGHT_COLOR.getBlue(), FILL_ALPHA);
		for (TileObject target : targets)
		{
			modelOutlineRenderer.drawOutline(target, OUTLINE_WIDTH, outlineColor, OUTLINE_FEATHER);

			// A translucent tile-ground fill in addition to the outline, so the target pops out more.
			// Uses the tile poly (from just the object's world position) rather than the object's own
			// clickbox/hull, since that's reliable across every TileObject subtype - the clickbox itself
			// wasn't (see the ModelOutlineRenderer note above).
			LocalPoint localPoint = LocalPoint.fromWorld(client, target.getWorldLocation());
			if (localPoint != null)
			{
				Shape tilePoly = Perspective.getCanvasTilePoly(client, localPoint);
				if (tilePoly != null)
				{
					graphics.setColor(fillColor);
					graphics.fill(tilePoly);
				}
			}
		}

		return null;
	}

	private static Color flash(Color base)
	{
		double phase = (System.currentTimeMillis() % FLASH_PERIOD_MILLIS) / (double) FLASH_PERIOD_MILLIS;
		double alpha = 0.35 + 0.65 * Math.abs(Math.sin(phase * Math.PI));
		return new Color(base.getRed(), base.getGreen(), base.getBlue(), (int) Math.round(alpha * 255));
	}
}
