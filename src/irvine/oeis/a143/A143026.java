package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A143026 Positive integers k such that the fourth power of the number of positive divisors of k equals k.
 * @author Georg Fischer
 */
public class A143026 extends FiniteSequence {

  /** Construct the sequence. */
  public A143026() {
    super(1, FINITE, new Z[0]);
    // For k = m^4, m = tau(k) is odd. In tau(m^4)/m only 3 can
    // contribute a factor above 1 (at most 5/3). Thus p >= 11,
    // 3^3, 5^2 and 7^2 are excluded by (4e+1)/p^e.
    for (int m = 1; m <= 9 * 5 * 7; m += 2) {
      final Z k = Z.valueOf(m).pow(4);
      if (Functions.SIGMA0.i(k) == m) {
        add(k);
      }
    }
  }
}
