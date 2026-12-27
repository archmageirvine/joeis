package irvine.oeis.a398;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A398875 a(0) = 1; a(n) = Sum_{k=0..n-1} (-1)^(n-k-1) * binomial(2*n,2*k)^2 * a(k).
 * @author Gregory Morse
 */
public class A398875 extends CachedSequence {

  /** Construct the sequence. */
  public A398875() {
    super(0, Integer.class, (self, n) -> {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int k = 0; k < n; ++k) {
        sum = sum.signedAdd(((n - k) & 1) != 0, Binomial.binomial(2L * n, 2L * k).square().multiply(self.a(k)));
      }
      return sum;
    });
  }
}
