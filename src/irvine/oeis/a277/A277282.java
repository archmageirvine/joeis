package irvine.oeis.a277;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A277282 Max coefficient in n-th Lucas polynomial.
 * @author Gregory Morse
 */
public class A277282 extends LambdaSequence {

  /** Construct the sequence. */
  public A277282() {
    super(0, n -> {
      if (n == 0) {
        return Z.TWO;
      }
      // Consecutive coefficients have decreasing ratio.
      long k = 0;
      while (k < n / 2 && (n - 2 * k) * (n - 2 * k - 1) > (n - k - 1) * (k + 1)) {
        ++k;
      }
      return Binomial.binomial(n - k, k).multiply(n).divide(n - k);
    });
  }
}
