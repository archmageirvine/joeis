package irvine.oeis.a125;

import irvine.math.MemoryFunctionInt2;
import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A125999 Square array A(g,h) = 1 if combinatorial game g has value greater than or equal to that of game h, otherwise 0, listed antidiagonally in order A(0,0), A(1,0), A(0,1), A(2,0), A(1,1), A(0,2), ...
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
