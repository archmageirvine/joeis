package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006997 Partitioning integers to avoid arithmetic progressions of length 3.
 * @author Sean A. Irvine
 */
public class A006997 extends CachedSequence {

  /** Construct the sequence. */
  public A006997() {
    super(0, Long.class, (self, n) -> n == 0 ? Z.ZERO : self.a(n / 3).multiply(3).add(n % 3).divide2());
  }
}
