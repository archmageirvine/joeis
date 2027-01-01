package irvine.oeis.a289;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A289726 Lexicographically earliest sequence of distinct positive terms such that, for any n &gt; 0, multiplying n by a(n) does not produce any carries when performed in base 2.
 * @author Gregory Morse
 */
public class A289726 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ONE;
  private long mN = 0;

  // A carry caused by this prefix cannot be undone by lower bits.
  private static int conflict(final Z n, final Z k) {
    Z product = Z.ZERO;
    for (int i = k.bitLength() - 1; i >= 0; --i) {
      product = product.shiftLeft(1);
      if (k.testBit(i)) {
        if (!product.and(n).isZero()) {
          return i;
        }
        product = product.or(n);
      }
    }
    return -1;
  }

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    Z k = mLeast;
    while (true) {
      final int bad = conflict(n, k);
      if (bad >= 0) {
        k = k.shiftRight(bad).add(1).shiftLeft(bad);
      } else if (mUsed.add(k)) {
        while (mUsed.contains(mLeast)) {
          mLeast = mLeast.add(1);
        }
        return k;
      } else {
        k = k.add(1);
      }
    }
  }
}
