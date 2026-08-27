package com.wildernessagility;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.ui.overlay.OverlayPosition;

@ConfigGroup("wildernessagility")
public interface WildernessAgilityConfig extends Config
{
	@ConfigItem(
		keyName = "overlayPosition",
		name = "Overlay position",
		description = "Where to place the Wilderness Agility stat box on screen.",
		position = 0
	)
	default OverlayLocation overlayPosition()
	{
		return OverlayLocation.BOTTOM_RIGHT;
	}

	@ConfigItem(
		keyName = "valuationMode",
		name = "Valuation mode",
		description = "How loot value is estimated. Auto picks Grand Exchange for normal accounts and"
			+ " Alchemy for any ironman account type, re-checked on login.",
		position = 1
	)
	default ValuationMode valuationMode()
	{
		return ValuationMode.AUTO;
	}

	@ConfigItem(
		keyName = "showObstacleGuide",
		name = "Highlight next obstacle",
		description = "Flash a green outline over whichever obstacle (or the dispenser) comes next in the lap.",
		position = 2
	)
	default boolean showObstacleGuide()
	{
		return true;
	}

	@Getter
	@AllArgsConstructor
	enum OverlayLocation
	{
		TOP_LEFT("Top left", OverlayPosition.TOP_LEFT),
		TOP_RIGHT("Top right", OverlayPosition.TOP_RIGHT),
		BOTTOM_LEFT("Bottom left", OverlayPosition.BOTTOM_LEFT),
		BOTTOM_RIGHT("Bottom right", OverlayPosition.BOTTOM_RIGHT),
		ABOVE_CHATBOX("Above chatbox", OverlayPosition.ABOVE_CHATBOX_RIGHT);

		private final String label;
		private final OverlayPosition position;

		@Override
		public String toString()
		{
			return label;
		}
	}

	enum ValuationMode
	{
		AUTO("Auto"),
		GRAND_EXCHANGE("Grand Exchange"),
		ALCHEMY("Alchemy");

		private final String label;

		ValuationMode(String label)
		{
			this.label = label;
		}

		@Override
		public String toString()
		{
			return label;
		}
	}
}
