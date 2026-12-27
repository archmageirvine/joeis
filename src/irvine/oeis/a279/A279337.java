package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a064.A064989;

/**
 * A279337 a(1) = 1, for n &gt; 1, if n is even, a(n) = A055938(n/2), otherwise a(n) = A005187(a(A064989(n))).
 * @author Gregory Morse
 */
public class A279337 extends CachedSequence {

  // The number of positive integers missing through A005187(k) is k - bitCount(k).
  // Locate the n-th missing integer without enumerating the complement A055938.
  static Z missing(final Z n) {
    Z lo = n;
    Z hi = n.add(n.bitLength() + 2);
    while (hi.subtract(lo).compareTo(Z.ONE) > 0) {
      final Z mid = lo.add(hi).divide2();
      if (mid.subtract(mid.bitCount()).compareTo(n) < 0) {
        lo = mid;
      } else {
        hi = mid;
      }
    }
    return n.add(lo);
  }

  protected A279337(final boolean recursive, final DirectSequence shift) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      if (n.isEven()) {
        return missing(recursive ? self.a(n.divide2()) : n.divide2());
      }
      final Z k = self.a(shift.a(n));
      return k.multiply2().subtract(k.bitCount());
    });
  }

  /** Construct the sequence. */
  public A279337() {
    this(false, new A064989());
  }
}
