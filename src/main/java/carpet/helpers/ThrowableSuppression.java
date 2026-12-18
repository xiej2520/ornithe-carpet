package carpet.helpers;


import carpet.utils.Messenger;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ThrowableSuppression {

    Text getSuppressionMessage();

    String getExceptionName();


    class StackOverflowSuppression extends StackOverflowError implements ThrowableSuppression {
        public World world;
        public BlockPos pos;

        public StackOverflowSuppression(String message, World world, BlockPos pos) {
            super(message);
            this.world = world;
            this.pos = pos;
        }

        @Override
        public Text getSuppressionMessage() {
            return buildMessage(this, world, pos);
        }

        @Override
        public String getExceptionName() {
            return "StackOverflowError";
        }

    }

    class ClassCastSuppression extends ClassCastException implements ThrowableSuppression {
        public World world;
        public BlockPos pos;

        public ClassCastSuppression(String message, World world, BlockPos pos) {
            super(message);
            this.world = world;
            this.pos = pos;
        }

        @Override
        public Text getSuppressionMessage() {
            return buildMessage(this, world, pos);
        }

        @Override
        public String getExceptionName() {
            return "ClassCastException";
        }
    }

    static Text buildMessage(ThrowableSuppression e, World world, BlockPos pos) {
        String exceptionName = e.getExceptionName();
        int x = pos.getX(), y = pos.getY(), z = pos.getZ();
        String dimension = world.dimension.getType().getKey();
        String block = world.getBlockState(pos).getBlock().getName();
        return Messenger.c(
                "ig You just caused a server crash: ",
                String.format("br %s ", exceptionName),
                String.format("^w %s: %s", exceptionName, e),
                "ig in ",
                Messenger.c(String.format("q %s [%d,%d,%d] ", dimension, x, y, z)),
                String.format("^w Click to teleport to [%d, %d, %d]\nDimension: %s\nBlock: %s", x, y, z, dimension, block),
                String.format("?/tp %d %d %d", x, y, z)
                //todo tick phase
//                , "ig during tick world"
        );
    }
}
