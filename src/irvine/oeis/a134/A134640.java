package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence1;
import irvine.util.Permutation;

/**
 * A134640 Permutational numbers (numbers with k different digits in k-positional system).
 * @author Gregory Morse
 */
public class A134640 extends Sequence1 {

  static boolean isPermutational(final Z n) {
    // A single leading zero is allowed, so k^(k-2) <= n < k^k.
    for (int k = 2; ; ++k) {
      final Z base = Z.valueOf(k);
      final Z min = base.pow(k - 2);
      if (n.compareTo(min) < 0) {
        return n.isZero();
      }
      if (n.compareTo(min.multiply(k).multiply(k)) < 0) {
        final int[] counts = ZUtils.digitCounts(n, k);
        int d = 1;
        while (d < k && counts[d] == 1) {
          ++d;
        }
        if (d == k) {
          return true;
        }
      }
    }
  }

  private final int mShift;
  private int mDigits = 1;
  private Permutation mPerm = new Permutation(1);

  protected A134640(final int shift) {
    mShift = shift;
  }

  /** Construct the sequence. */
  public A134640() {
    this(0);
  }

  @Override
  public Z next() {
    int[] digits = mPerm.next();
    if (digits == null) {
      mPerm = new Permutation(++mDigits);
      digits = mPerm.next();
    }
    Z res = Z.ZERO;
    for (final int d : digits) {
      res = res.multiply(mDigits).add(d + mShift);
    }
    return res;
  }
}
