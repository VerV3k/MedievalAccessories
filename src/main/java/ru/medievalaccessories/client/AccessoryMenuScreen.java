
package ru.medievalaccessories.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

import ru.medievalaccessories.AccessoryNetwork;

public class AccessoryMenuScreen extends Screen {

    private static final String[][] ITEMS = {
        {"elf_ears", "Эльфийские уши"},
        {"demon_horns", "Рога демона"},
        {"crown", "Корона"},
        {"royal_circlet", "Королевская диадема"},
        {"laurel_wreath", "Лавровый венок"},
        {"wizard_hat", "Шляпа мага"},
        {"headband", "Повязка"},
        {"deer_antlers", "Оленьи рога"}
    };

    public AccessoryMenuScreen() {
        super(Component.literal("Головные украшения"));
    }

    @Override
    protected void init() {
        int buttonWidth = 150;
        int gap = 10;

        int startX = this.width / 2 - buttonWidth - gap / 2;
        int startY = this.height / 2 - 65;

        for (int i = 0; i < ITEMS.length; i++) {
            final String key = ITEMS[i][0];
            final String name = ITEMS[i][1];

            int col = i % 2;
            int row = i / 2;

            addRenderableWidget(
                Button.builder(
                    Component.literal(name),
                    button -> AccessoryNetwork.sendSelection(key)
                )
                .bounds(
                    startX + col * (buttonWidth + gap),
                    startY + row * 28,
                    buttonWidth,
                    20
                )
                .build()
            );
        }

        // Снять все украшения
        addRenderableWidget(
            Button.builder(
                Component.literal("Снять все украшения"),
                button -> AccessoryNetwork.sendSelection("")
            )
            .bounds(
                this.width / 2 - 155,
                startY + 4 * 28 + 5,
                310,
                20
            )
            .build()
        );

        // Закрыть меню
        addRenderableWidget(
            Button.builder(
                Component.literal("Закрыть"),
                button -> onClose()
            )
            .bounds(
                this.width / 2 - 60,
                startY + 4 * 28 + 32,
                120,
                20
            )
            .build()
        );

        // Регулировка высоты
        addRenderableWidget(
            Button.builder(
                Component.literal("Выше"),
                button -> AccessoryClientConfig.adjustHeight(-1.0D)
            )
            .bounds(
                this.width / 2 - 112,
                startY + 4 * 28 + 72,
                70,
                20
            )
            .build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Ниже"),
                button -> AccessoryClientConfig.adjustHeight(1.0D)
            )
            .bounds(
                this.width / 2 + 42,
                startY + 4 * 28 + 72,
                70,
                20
            )
            .build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Сброс"),
                button -> AccessoryClientConfig.resetHeight()
            )
            .bounds(
                this.width / 2 - 35,
                startY + 4 * 28 + 72,
                70,
                20
            )
            .build()
        );
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        renderBackground(graphics);

        graphics.drawCenteredString(
            this.font,
            this.title,
            this.width / 2,
            this.height / 2 - 91,
            0xFFFFFF
        );

        graphics.drawCenteredString(
            this.font,
            "Нажимай на украшения, чтобы включать и выключать их",
            this.width / 2,
            this.height / 2 - 78,
            0xCFCFCF
        );

        graphics.drawCenteredString(
            this.font,
            "Высота: " +
                String.format(
                    java.util.Locale.ROOT,
                    "%.0f",
                    AccessoryClientConfig.getHeightOffset()
                ) + " px",
            this.width / 2,
            this.height / 2 + 111,
            0xFFFFFF
        );

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
