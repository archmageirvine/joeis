package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A403125 allocated for Marco Mantovanelli.
 * @author Sean A. Irvine
 */
public class A403125 extends CachedSequence {

  /** Construct the sequence. */
  public A403125() {
    super(1, Long.class, (self, n) -> n <= 3 ? Z.ONE : self.a(n - self.a(n - 1).longValueExact()).add(self.a(n - self.a(n - 2).longValueExact())).add(self.a(n - self.a(n - 3).longValueExact())).multiply(5).divide(12).add(1));
  }
}
