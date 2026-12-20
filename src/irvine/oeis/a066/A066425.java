package irvine.oeis.a066;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A066425 a(1) = 1; thereafter a(n) is the smallest number &gt; a(n-1) such that a(n) minus any sum of distinct earlier terms is not already in the sequence.
 * @author Sean A. Irvine
 */
public class A066425 extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();
  private Z mSum = Z.ZERO;

  private boolean forbidden(final Z n) {
    // Remove the one term that may occur twice. The remaining subset
    // sum is greedy since each term exceeds the sum of its predecessors.
    for (int i = mTerms.size() - 1; i >= 0; --i) {
      Z t = n.subtract(mTerms.get(i));
      if (t.compareTo(mSum) > 0) {
        break;
      }
      for (int j = mTerms.size() - 1; j >= 0; --j) {
        final Z v = mTerms.get(j);
        if (t.compareTo(v) >= 0) {
          t = t.subtract(v);
        }
      }
      if (t.isZero()) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    // With last term a, adding a to each representation below a
    // covers the gap up to 2a, and a + a is also forbidden.
    Z k = mTerms.isEmpty() ? Z.ONE : mTerms.get(mTerms.size() - 1).multiply2().add(1);
    while (forbidden(k)) {
      k = k.add(1);
    }
    mTerms.add(k);
    mSum = mSum.add(k);
    return k;
  }
}
