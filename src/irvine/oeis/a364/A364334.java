package irvine.oeis.a364;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A364334 a(2) = 0; a(n) = a(n-1) + 1 if n is an odd prime; otherwise a(n) = max{a(k) : k is divisor of n, 1 &lt; k &lt; n}.
 * @author Gregory Morse
 */
public class A364334 extends CachedSequence {

  /** Construct the sequence. */
  public A364334() {
    super(2, (self, n) -> {
      if (Z.TWO.equals(n)) {
        return Z.ZERO;
      }
      if (n.isProbablePrime()) {
        return self.a(n.subtract(1)).add(1);
      }
      Z max = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne() && !d.equals(n)) {
          max = max.max(self.a(d));
        }
      }
      return max;
    });
  }
}
