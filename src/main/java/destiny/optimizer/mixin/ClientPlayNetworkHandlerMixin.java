package destiny.optimizer.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerMixin {

    @Inject(method = "onPlaySound", at = @At("HEAD"))
    private void onPlaySound(PlaySoundS2CPacket packet, CallbackInfo ci) {
        if (packet.getSound().value() == SoundEvents.ENTITY_GENERIC_EXPLODE.value()) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.world != null) {
                double x = packet.getX();
                double y = packet.getY();
                double z = packet.getZ();

                // Find crystals around this explosion sound and kill them client-side immediately
                Box box = new Box(x - 1.5, y - 1.5, z - 1.5, x + 1.5, y + 1.5, z + 1.5);
                List<EndCrystalEntity> crystals = client.world.getEntitiesByClass(
                        EndCrystalEntity.class,
                        box,
                        crystal -> true
                );

                for (EndCrystalEntity crystal : crystals) {
                    crystal.setRemoved(Entity.RemovalReason.KILLED);
                }
            }
        }
    }
}

