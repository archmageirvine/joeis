package irvine.oeis.a126;

import irvine.math.MemoryFunctionInt2;
import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A126010 Antidiagonals of the indicator of equality of two combinatorial games.
 * @author Gregory Morse
 */
public class A126010 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A126010() {
    super(new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int g, final int h) {
        return ShortGame.equivalent(Z.valueOf(g), Z.valueOf(h)) ? Z.ONE : Z.ZERO;
      }
    });
  }
}
