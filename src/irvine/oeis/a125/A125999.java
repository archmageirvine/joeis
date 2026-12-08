package irvine.oeis.a125;

import irvine.math.MemoryFunctionInt2;
import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A125999 Antidiagonals of the indicator of the comparison of two combinatorial games.
 * @author Gregory Morse
 */
public class A125999 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A125999() {
    super(new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int h, final int g) {
        return ShortGame.atLeast(Z.valueOf(g), Z.valueOf(h)) ? Z.ONE : Z.ZERO;
      }
    });
  }
}
