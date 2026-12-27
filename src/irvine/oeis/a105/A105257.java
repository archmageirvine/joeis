package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A105257 Cayley (or multiplication) table of S_3, the symmetric group on three letters, read by rows.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A105257 extends FiniteSequence {

  /** Construct the sequence. */
  public A105257() {
    super(0, FINITE, new Z[0]);
    // Label s^b r^i by 1 + 2i + b with r = (123), s = (12). Then rs = sr^(-1).
    for (int row = 0; row < 6; ++row) {
      for (int col = 0; col < 6; ++col) {
        final int exponent = col / 2 + ((col & 1) == 0 ? row / 2 : -row / 2);
        add(Z.valueOf(1 + 2 * Math.floorMod(exponent, 3) + ((row ^ col) & 1)));
      }
    }
  }
}
