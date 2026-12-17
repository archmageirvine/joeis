package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A087774 a(1) = 1, a(2) = a(3) = 2; a(n) = 3*a(a(n-1)) - 3*a(n-a(n-1)) + a(n-3).
 * @author Sean A. Irvine
 */
public class A087774 extends CachedSequence {

  /** Construct the sequence. */
  public A087774() {
    super(1, Long.class, (self, n) -> {
      if (n == 1) {
        return Z.ONE;
      }
      if (n <= 3) {
        return Z.TWO;
      }
      return self.a(self.a(n - 1)).multiply(3).subtract(self.a(n - self.a(n - 1).longValueExact()).multiply(3)).add(self.a(n - 3));
    });
  }
}

