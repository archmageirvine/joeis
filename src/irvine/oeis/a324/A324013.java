package irvine.oeis.a324;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002872;

/**
 * A324013 Number of self-complementary set partitions of {1, ..., n} with no singletons.
 * @author Gregory Morse
 */
public class A324013 extends Sequence0 {

  private final Sequence mPairs = new A002872();
  private final List<Z> mCounts = new ArrayList<>();
  private Z mOdd = null;

  @Override
  public Z next() {
    if (mOdd != null) {
      final Z result = mOdd;
      mOdd = null;
      return result;
    }
    // Exclude singleton pairs. For odd size the middle point must
    // instead share its block with a nonempty set of mirrored pairs.
    final int n = mCounts.size();
    final Z total = mPairs.next();
    Z even = total;
    for (int k = 0; k < n; ++k) {
      even = even.subtract(Binomial.binomial(n, k).multiply(mCounts.get(k)));
    }
    mCounts.add(even);
    mOdd = total.subtract(even);
    return even;
  }
}
