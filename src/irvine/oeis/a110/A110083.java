package irvine.oeis.a110;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A110083 a(n+1) = Sum_{k=0..n} (n!/k!)*binomial(n,k)*a(k).
 * @author Gregory Morse
 */
public class A110083 extends CachedSequence {

  /** Construct the sequence. */
  public A110083() {
    super(0, Integer.class, (self, n) -> {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = self.a(n - 1);
      Z prod = Z.ONE;
      for (int k = n - 2; k >= 0; --k) {
        prod = prod.multiply(k + 1);
        sum = sum.add(Binomial.binomial(n - 1, k).multiply(prod).multiply(self.a(k)));
      }
      return sum;
    });
  }
}
