package irvine.oeis;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BiPredicate;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Alternating products of the parts of an integer partition.
 * @author Gregory Morse
 */
public class AlternatingPartitionProducts extends Sequence0 {

  private final boolean mReverse;
  private final Set<Q> mSeen;
  private final BiPredicate<Q, Boolean> mAccept;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param reverse start from the smallest part
   * @param distinct count each product only once
   * @param accept predicate on the product and oddness of the length
   */
  protected AlternatingPartitionProducts(final boolean reverse, final boolean distinct, final BiPredicate<Q, Boolean> accept) {
    mReverse = reverse;
    mSeen = distinct ? new HashSet<>() : null;
    mAccept = accept;
  }

  // Equal pairs cancel without changing the parity. Enumerate only the distinct
  // parts left after cancellation; the pairs form an unrestricted partition.
  private Z count(final int n, final int max, final Q product, final boolean odd) {
    Z sum = Z.ZERO;
    if ((n & 1) == 0) {
      final Q q = mReverse && !odd ? product.reciprocal() : product;
      if (mAccept.test(q, odd)) {
        if (mSeen == null) {
          sum = Functions.PARTITIONS.z(n / 2);
        } else {
          mSeen.add(q);
        }
      }
    }
    for (int k = Math.min(max, n); k > 0; --k) {
      sum = sum.add(count(n - k, k - 1, odd ? product.divide(k) : product.multiply(k), !odd));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (mSeen != null) {
      mSeen.clear();
    }
    ++mN;
    final Z result = count(mN, mN, Q.ONE, false);
    return mSeen == null ? result : Z.valueOf(mSeen.size());
  }
}
