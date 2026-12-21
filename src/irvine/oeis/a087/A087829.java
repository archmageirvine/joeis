package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A087829 a(n) = a(a(abs(n - a(n-1)))) + a(abs(n - a(n-4))).
 * @author Sean A. Irvine
 */
public class A087829 extends CachedSequence {

  /** Construct the sequence. */
  public A087829() {
    super(1, Long.class, (self, n) -> n <= 4 ? Z.ONE : self.a(self.a(Math.abs(n - self.a(n - 1).longValueExact()))).add(self.a(Math.abs(n - self.a(n - 4).longValueExact()))));
  }
}
