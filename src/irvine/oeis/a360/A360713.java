package irvine.oeis.a360;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;

/**
 * A360713 Sum of all prime encoded perfect partitions of n.
 * @author Gregory Morse
 */
public class A360713 extends CachedSequence {

  /** Construct the sequence. */
  public A360713() {
    super(0, Long.class, (self, n) -> sum(self, n));
  }

  private static Z sum(final DirectSequence self, final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    Z result = Z.ZERO;
    for (final Z place : Jaguar.factor(n + 1).divisors()) {
      final long preceding = place.longValueExact();
      if (preceding <= n) {
        result = result.add(self.a(preceding - 1).multiply(Functions.PRIME.z(place).pow((n + 1) / preceding - 1)));
      }
    }
    return result;
  }
}
