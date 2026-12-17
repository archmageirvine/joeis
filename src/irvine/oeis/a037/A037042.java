package irvine.oeis.a037;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A037042 2-White numbers (take power 2, sum 2-digit groups to get same number).
 * @author Georg Fischer, Gregory Morse
 */
public class A037042 extends FiniteSequence {

  private static boolean isWhite(final long n, final int k, final long base, final long tail) {
    // All full blocks have weight 1 modulo base - 1. The short
    // rightmost block, if present, shifts their weights by tail.
    final long last = LongUtils.modPow(n, k, tail);
    if (((n - last) * tail + last - LongUtils.modPow(n, k, base - 1)) % (base - 1) != 0) {
      return false;
    }
    Z power = Z.valueOf(n).pow(k).divide(tail);
    long sum = last;
    while (!power.isZero()) {
      final Z[] qr = power.divideAndRemainder(base);
      sum += qr[1].longValueExact();
      power = qr[0];
    }
    return sum == n;
  }

  protected A037042(final int k, final boolean fromLeft) {
    super(1, FINITE, new Z[0]);
    final long base = LongUtils.pow(10, k);
    // An m-digit n gives at most m blocks. For k <= 7 and m >= k+2,
    // m * (base - 1) is less than the smallest m-digit number.
    final long limit = (k + 1) * (base - 1);
    long n = 0;
    for (int digits = 1; n <= limit; ++digits) {
      final long end = Math.min(limit, Z.TEN.pow(digits).subtract(1).root(k).longValueExact());
      final long tail = fromLeft ? LongUtils.pow(10, digits % k) : 1;
      while (n <= end) {
        if (isWhite(n, k, base, tail)) {
          add(Z.valueOf(n));
        }
        ++n;
      }
    }
  }

  /** Construct the sequence. */
  public A037042() {
    this(2, false);
  }
}
