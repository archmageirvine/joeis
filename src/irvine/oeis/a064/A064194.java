package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A064194 a(2n) = 3*a(n), a(2n+1) = 2*a(n+1)+a(n), with a(1) = 1.
 * @author Sean A. Irvine
 */
public class A064194 extends CachedSequence {

  /** Construct the sequence. */
  public A064194() {
    super(1, Integer.class, (self, n) -> {
      if (n == 1) {
        return Z.ONE;
      }
      return (n & 1) == 0 ? self.a(n / 2).multiply(3) : self.a(n / 2).add(self.a(n / 2 + 1).multiply2());
    });
  }
}
