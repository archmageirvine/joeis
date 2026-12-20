package irvine.oeis.a252;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A252707 "Smallest interesting" sequence such that each term has as many digits as the previous term's value.
 * @author Georg Fischer
 */
public class A252707 extends CachedSequence {

  /** Construct the sequence. */
  public A252707() {
    super(1, Long.class, (self, n) -> n == 1 ? Z.TWO : Z.TEN.pow(self.a(n - 1).subtract(1)));
  }
}
