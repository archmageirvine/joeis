package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A173566 a(n+1) = a(n)^a(n), with a(1) = 2.
 * @author Georg Fischer
 */
public class A173566 extends CachedSequence {

  /** Construct the sequence. */
  public A173566() {
    super(1, Long.class, (self, n) -> n == 1 ? Z.TWO : self.a(n - 1).pow(self.a(n - 1)));
  }
}
