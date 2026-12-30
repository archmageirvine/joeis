package irvine.oeis.a303;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryTripleCounts;
import irvine.oeis.triangle.LambdaTable;

/**
 * A303696 Number A(n,k) of binary words of length n with k times as many occurrences of subword 101 as occurrences of subword 010; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A303696 extends LambdaTable {

  private final BinaryTripleCounts mCounts = new BinaryTripleCounts(-1);
  private final List<Z[]> mRows = new ArrayList<>();

  private Z count(final int n, final int k) {
    while (mRows.size() <= n) {
      final int r = mRows.size();
      final Z[] row = new Z[r + 1];
      for (int j = 0; j <= r; ++j) {
        row[j] = mCounts.count(r, j);
      }
      mRows.add(row);
    }
    return mRows.get(n)[Math.min(k, n)];
  }

  /** Construct the sequence. */
  public A303696() {
    super(0, 0, d -> new Integer[] {0, d}, null);
    mLambda = (d, n) -> count(n, d - n);
  }
}
