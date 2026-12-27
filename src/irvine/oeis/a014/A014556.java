package irvine.oeis.a014;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A014556 Euler's "Lucky" numbers: n such that m^2-m+n is prime for m=0..n-1.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A014556 extends FiniteSequence {

  /** Construct the sequence. */
  public A014556() {
    super(1, FINITE, new Z[0]);
    // Rabinowitsch: 4n - 1 must be a Heegner number, hence at most 163.
    for (long n = 2; 4 * n - 1 <= 163; ++n) {
      long m = 0;
      while (m < n && Z.valueOf(m * (m - 1) + n).isPrime()) {
        ++m;
      }
      if (m == n) {
        add(Z.valueOf(n));
      }
    }
  }
}
