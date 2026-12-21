package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A403125 a(1) = a(2) = a(3) = 1; for n &gt;= 4, a(n) = 1 + floor(5*(a(n-a(n-1)) + a(n-a(n-2)) + a(n-a(n-3)))/12).
 * @author Sean A. Irvine
 */
public class A403125 extends CachedSequence {

  /** Construct the sequence. */
  public A403125() {
    super(1, Long.class, (self, n) -> n <= 3 ? Z.ONE : self.a(n - self.a(n - 1).longValueExact()).add(self.a(n - self.a(n - 2).longValueExact())).add(self.a(n - self.a(n - 3).longValueExact())).multiply(5).divide(12).add(1));
  }
}
