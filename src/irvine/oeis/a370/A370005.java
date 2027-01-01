package irvine.oeis.a370;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008284;

/**
 * A370005 Number T(n,k) of ordered pairs of partitions of n with exactly k common parts; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A370005 extends Sequence0 {

  private final A008284 mParts = new A008284();
  private final List<Z> mDisjoint = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  protected Z count(final Z ordered, final Z diagonal) {
    return ordered;
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
      // Remove the common multiset to leave two partitions with disjoint supports.
      Z d = Functions.PARTITIONS.z(mN).square();
      for (int j = 0; j < mN; ++j) {
        d = d.subtract(mDisjoint.get(j).multiply(Functions.PARTITIONS.z(mN - j)));
      }
      mDisjoint.add(d);
    }
    if (mN == 0) {
      return Z.ONE;
    }
    if (mK == 0) {
      return count(mDisjoint.get(mN), Z.ZERO);
    }
    Z sum = Z.ZERO;
    for (int j = mK; j <= mN; ++j) {
      sum = sum.add(mParts.a(j, mK).multiply(mDisjoint.get(mN - j)));
    }
    return count(sum, mParts.a(mN, mK));
  }
}
