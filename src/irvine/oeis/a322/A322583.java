package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A322583 a(n) is the number of factorizations of n into factorial numbers larger than one; a(1) = 1.
 * @author Sean A. Irvine
 */
public class A322583 extends CachedSequence {

  /** Construct the sequence. */
  public A322583() {
    super(1);
  }

  // After Antti Karttunen. Choose factors in nonincreasing order.
  protected Z count(final Z n, final int limit) {
    if (Z.ONE.equals(n)) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 2; k <= limit; ++k) {
      final Z f = Functions.FACTORIAL.z(k);
      final Z[] qr = n.divideAndRemainder(f);
      if (!qr[1].isZero()) {
        break;
      }
      sum = sum.add(count(qr[0], k));
    }
    return sum;
  }

  @Override
  protected Z compute(final Z n) {
    return count(n, n.bitLength() + 1);
  }
}
