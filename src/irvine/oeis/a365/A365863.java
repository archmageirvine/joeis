package irvine.oeis.a365;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A365863 a(0) = 1; thereafter a(n) = n*Sum_{k = 0..n-1} binomial(n, k)*(-1)^(1+n+k)*a(k).
 * @author Gregory Morse
 */
public class A365863 extends CachedSequence {

  /** Construct the sequence. */
  public A365863() {
    super(0, Integer.class, (self, n) -> {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int k = 0; k < n; ++k) {
        sum = sum.signedAdd(((n - k) & 1) != 0, Binomial.binomial(n, k).multiply(self.a(k)));
      }
      return sum.multiply(n);
    });
  }
}
