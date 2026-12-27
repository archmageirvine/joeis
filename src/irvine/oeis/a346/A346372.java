package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A346372 a(0) = 1; a(n) = n * a(n-1) + (1/n) * Sum_{k=3..n} (binomial(n,k) * k!)^2 * a(n-k) / k.
 * @author Gregory Morse
 */
public class A346372 extends CachedSequence {

  /** Construct the sequence. */
  public A346372() {
    super(0, Integer.class, (self, n) -> {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      Z prod = Z.valueOf(n).multiply(n - 1);
      for (int k = 3; k <= n; ++k) {
        prod = prod.multiply(n - k + 1);
        sum = sum.add(prod.square().divide(k).multiply(self.a(n - k)));
      }
      return self.a(n - 1).multiply(n).add(sum.divide(n));
    });
  }
}
