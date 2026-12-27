package irvine.oeis.a119;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A119649 a(0)=0, a(1)=1; for n &gt;= 1, a(n+1) = (n+2)*a(n) + 2*Sum_{k=2..n-1} binomial(n, k)*a(k)*a(n-k+1).
 * @author Gregory Morse
 */
public class A119649 extends CachedSequence {

  /** Construct the sequence. */
  public A119649() {
    super(0, Integer.class, (self, n) -> {
      if (n < 2) {
        return Z.valueOf(n);
      }
      Z sum = self.a(n - 1).multiply(n + 1);
      for (int k = 2; k < n - 1; ++k) {
        sum = sum.add(Binomial.binomial(n - 1, k).multiply(self.a(k)).multiply(self.a(n - k)).multiply2());
      }
      return sum;
    });
  }
}
