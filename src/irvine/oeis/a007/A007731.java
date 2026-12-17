package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007731 a(n) = a(floor(n/2)) + a(floor(n/3)) + a(floor(n/6)), with a(0) = 1.
 * @author Sean A. Irvine
 */
public class A007731 extends CachedSequence {

  /** Construct the sequence. */
  public A007731() {
    super(0, Long.class, (self, n) -> n == 0 ? Z.ONE : self.a(n / 2).add(self.a(n / 3)).add(self.a(n / 6)));
  }
}
