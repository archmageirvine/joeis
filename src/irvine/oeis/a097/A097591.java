package irvine.oeis.a097;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A097591 Triangle read by rows: T(n,k) is the number of permutations of [n] with exactly k increasing runs of odd length.
 * @author Gregory Morse
 */
public class A097591 extends BaseTriangle {

  private final List<Z[]> mCounts = new ArrayList<>();

  /** Construct the sequence. */
  public A097591() {
    super(0, 0, 0);
    mCounts.add(new Z[] {Z.ONE});
  }

  private void advance() {
    // The reciprocal EGF has coefficient (-t)^j - (-t)^(j-2) for j >= 2.
    final int n = mCounts.size();
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    Z bin = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      bin = bin.multiply(j - n - 1).divide(j);
      final Z[] prev = mCounts.get(n - j);
      for (int k = (n - j) & 1; k < prev.length; k += 2) {
        final Z t = prev[k].multiply(bin);
        row[k + j] = row[k + j].subtract(t);
        if (j >= 2) {
          row[k + j - 2] = row[k + j - 2].add(t);
        }
      }
    }
    mCounts.add(row);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    while (mCounts.size() <= n) {
      advance();
    }
    return mCounts.get(n)[k];
  }
}
