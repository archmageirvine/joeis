package irvine.oeis.a317;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A317139 Number of permutations of [n] with exactly floor(n/2) increasing runs of length two.
 * @author Gregory Morse
 */
public class A317139 extends Sequence0 {

  private final List<Z> mCounts = new ArrayList<>();

  @Override
  public Z next() {
    // Merge initial pairs by inclusion-exclusion. For odd n the merged block
    // may also include the unique singleton in any of its possible positions.
    final int n = mCounts.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    Z bin = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      bin = bin.multiply(n - k + 1).divide(k);
      if ((k & 1) == 0 || (n & 1) != 0) {
        final Z term = bin.multiply(mCounts.get(n - k)).multiply((k & 1) == 0 ? 1 : (k + 1) / 2);
        sum = (k & 3) == 1 || (k & 3) == 2 ? sum.add(term) : sum.subtract(term);
      }
    }
    mCounts.add(sum);
    return sum;
  }
}
