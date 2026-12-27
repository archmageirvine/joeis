package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A328864 For any three-digit number k = hdu, f(k) = (h+d+u) + (h*d+d*u+u*h) + (h*d*u). This sequence consists of the numbers k for which the ratio k/f(k) is an integer.
 * @author Georg Fischer, Gregory Morse
 */
public class A328864 extends FiniteSequence {

  /** Construct the sequence. */
  public A328864() {
    super(1, FINITE, new Z[0]);
    for (int k = 100; k < 1000; ++k) {
      final int f = (1 + k / 100) * (1 + k / 10 % 10) * (1 + k % 10) - 1;
      if (k % f == 0) {
        add(Z.valueOf(k));
      }
    }
  }
}
