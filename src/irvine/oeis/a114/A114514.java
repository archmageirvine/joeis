package irvine.oeis.a114;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A114514 The digits on a numerical pad from upper left to lower right.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A114514 extends FiniteSequence {

  /** Construct the sequence. */
  public A114514() {
    super(1, FINITE, new Z[0]);
    for (int row = 2; row >= 0; --row) {
      for (int col = 1; col <= 3; ++col) {
        add(Z.valueOf(3 * row + col));
      }
    }
    add(Z.ZERO);
  }
}
