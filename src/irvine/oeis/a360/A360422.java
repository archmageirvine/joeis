package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A360422 Numbers k such that k^2 + (sum of fourth powers of the digits of k^2) is a square.
 * @author Georg Fischer, Gregory Morse
 */
public class A360422 extends FiniteSequence {

  /** Construct the sequence. */
  public A360422() {
    super(1, FINITE, new Z[0]);
    // If k >= 40000, then 2k + 1 exceeds 9^4 times the number of digits of k^2.
    for (int k = 0; k < 40000; ++k) {
      int sum = k * k;
      for (int m = sum; m != 0; m /= 10) {
        final int d = m % 10;
        sum += d * d * d * d;
      }
      if (Z.valueOf(sum).isSquare()) {
        add(Z.valueOf(k));
      }
    }
  }
}
