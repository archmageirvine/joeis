package irvine.oeis.a345;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A345341 Total number of cycles in all permutations of [n] having cycles of the form (c1, c2, ..., c_m) where c1 = min_{i&gt;=1} c_i and c_j = min_{i&gt;=j} c_i or c_j = max_{i&gt;=j} c_i.
 * @author Gregory Morse
 */
public class A345341 extends Sequence0 {

  /** Construct the sequence. */
  public A345341() {
    super();
  }

  private final List<Z> mCounts = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mTotals = new ArrayList<>(List.of(Z.ZERO));
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    Z count = Z.ZERO;
    Z total = Z.ZERO;
    Z choose = Z.ONE;
    for (int k = 1; k <= mN; ++k) {
      final Z ways = choose.shiftLeft(Math.max(0, k - 2));
      final Z countRest = mCounts.get(mN - k);
      count = count.add(ways.multiply(countRest));
      total = total.add(ways.multiply(mTotals.get(mN - k).add(countRest)));
      if (k < mN) {
        choose = choose.multiply(mN - k).divide(k);
      }
    }
    mCounts.add(count);
    mTotals.add(total);
    return total;
  }
}
