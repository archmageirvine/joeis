package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A162414 a(0)=3 and a(n+1)=a(n)^a(n).
 * @author Georg Fischer
 */
public class A162414 extends CachedSequence {

  /** Construct the sequence. */
  public A162414() {
    super(0, Long.class, (self, n) -> n == 0 ? Z.THREE : self.a(n - 1).pow(self.a(n - 1)));
  }
}
