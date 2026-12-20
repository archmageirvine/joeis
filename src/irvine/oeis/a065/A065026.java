package irvine.oeis.a065;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A065026 a(1) = 1; for n&gt;1, a(n) = smallest number that is not a sum or product of any subset of the numbers a(1) to a(n-1).
 * @author Sean A. Irvine
 */
public class A065026 extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();
  private final TreeMap<Z, Z> mSums = new TreeMap<>();

  {
    mSums.put(Z.ZERO, Z.ZERO);
  }

  private boolean product(final Z n, final int end) {
    if (Z.ONE.equals(n)) {
      return true;
    }
    for (int k = end - 1; k > 0; --k) {
      final Z[] qr = n.divideAndRemainder(mTerms.get(k));
      if (qr[1].isZero() && product(qr[0], k)) {
        return true;
      }
    }
    return false;
  }

  private void include(final Z n) {
    // Merge the old intervals of subset sums with their translates by n.
    final TreeMap<Z, Z> both = new TreeMap<>(mSums);
    mSums.forEach((lo, hi) -> both.merge(lo.add(n), hi.add(n), Z::max));
    mSums.clear();
    for (final Map.Entry<Z, Z> e : both.entrySet()) {
      if (mSums.isEmpty() || mSums.lastEntry().getValue().add(1).compareTo(e.getKey()) < 0) {
        mSums.put(e.getKey(), e.getValue());
      } else {
        mSums.merge(mSums.lastKey(), e.getValue(), Z::max);
      }
    }
  }

  @Override
  public Z next() {
    Z n = mSums.firstEntry().getValue().add(1);
    while (!mTerms.isEmpty() && product(n, mTerms.size())) {
      n = n.add(1);
      final Z end = mSums.get(n);
      if (end != null) {
        n = end.add(1);
      }
    }
    mTerms.add(n);
    include(n);
    return n;
  }
}
