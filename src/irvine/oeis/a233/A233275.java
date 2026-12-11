package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a005.A005187;

/**
 * A233275 Permutation of nonnegative integers obtained by entangling complementary pair A005187 &amp; A055938 with even and odd numbers.
 * @author Gregory Morse
 */
public class A233275 extends CachedSequence {

  /** Construct the sequence. */
  public A233275() {
    super(0);
  }

  private final A005187 mEven = new A005187();

  @Override
  protected Z compute(final Z n) {
    if (n.compareTo(Z.ONE) <= 0) {
      return n;
    }
    // Locate n in the image of A005187, or rank it in the complement.
    Z lo = Z.ZERO;
    Z hi = n.add(1);
    while (hi.subtract(lo).compareTo(Z.ONE) > 0) {
      final Z mid = lo.add(hi).divide2();
      if (mEven.a(mid).compareTo(n) <= 0) {
        lo = mid;
      } else {
        hi = mid;
      }
    }
    return mEven.a(lo).equals(n) ? a(lo.subtract(1)).multiply2() : a(n.subtract(lo)).multiply2().add(1);
  }
}
