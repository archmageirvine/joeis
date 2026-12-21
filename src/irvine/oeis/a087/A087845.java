package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A087845 a(n) = a(min(n-1,abs(n - a(n-1)))) + a(a(a(abs(n - a(n-3))))).
 * @author Sean A. Irvine
 */
public class A087845 extends CachedSequence {

  /** Construct the sequence. */
  public A087845() {
    super(1, Long.class, (self, n) -> n <= 3 ? Z.ONE : self.a(Math.min(n - 1, Math.abs(n - self.a(n - 1).longValueExact()))).add(self.a(self.a(self.a(Math.abs(n - self.a(n - 3).longValueExact()))))));
  }
}
