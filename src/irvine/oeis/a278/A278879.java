package irvine.oeis.a278;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A278879 a(n) = Sum_{k=0..n-1} (k+1)*binomial(n,k) * a(k) for n &gt; 0 with a(0) = 1.
 * @author Gregory Morse
 */
public class A278879 extends CachedSequence {

  /** Construct the sequence. */
  public A278879() {
    super(0, Integer.class, (self, n) -> {
      Z sum = Z.ONE;
      for (int k = 1; k < n; ++k) {
        sum = sum.add(Binomial.binomial(n, k).multiply(k + 1).multiply(self.a(k)));
      }
      return sum;
    });
  }
}
