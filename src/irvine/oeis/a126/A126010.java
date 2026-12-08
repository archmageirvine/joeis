package irvine.oeis.a126;

import irvine.math.MemoryFunctionInt2;
import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A126010 Square array A(g,h) = 1 if combinatorial games g and h have the same value, 0 if they differ, listed antidiagonally in order A(0,0), A(1,0), A(0,1), A(2,0), A(1,1), A(0,2), ...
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
