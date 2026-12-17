package irvine.oeis.a014;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A014645 a(n) = (n-1)^a(1) + (n-2)^a(2) + (n-3)^a(3) + ... + 1^a(n-1).
 * @author Sean A. Irvine
 */
public class A014645 extends CachedSequence {

  /** Construct the sequence. */
  public A014645() {
    super(1, Integer.class, (self, n) -> {
      Z sum = Z.ONE;
      for (int k = 2; k < n; ++k) {
        sum = sum.add(Z.valueOf(k).pow(self.a(n - k).intValueExact()));
      }
      return sum;
    });
  }
}
