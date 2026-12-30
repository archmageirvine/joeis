package irvine.oeis.a227;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A227141 Array A(n,k) where A(1,k)=1 for row 1, and subsequent rows A(n &gt; 1, k) are computed by recurrences related to Bulgarian Solitaire; square array A(n,k), with row n &gt;= 1, column k &gt;= 0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A227141 extends LambdaTable {

  private final List<List<Integer>> mRows = new ArrayList<>();

  private int entry(final int n, final int k, final List<Integer> row) {
    if (k == 0 || n == 1) {
      return 1;
    }
    if (k <= n) {
      return Math.min(k, n - 1);
    }
    if (k < 2 * n) {
      return k == n + 1 ? k : n;
    }
    int i = 1;
    while (row.get(k - i) >= i) {
      ++i;
    }
    return i - 1;
  }

  private Z value(final int n, final int k) {
    while (mRows.size() < n) {
      mRows.add(new ArrayList<>());
    }
    final List<Integer> row = mRows.get(n - 1);
    while (row.size() <= k) {
      row.add(entry(n, row.size(), row));
    }
    return Z.valueOf(row.get(k));
  }

  protected A227141(final boolean sections) {
    super(sections ? 1 : 0, 1, n -> sections ? new Integer[] {n, n * n} : new Integer[] {1, n}, null);
    mLambda = sections ? this::value : (n, k) -> value(k, n - k);
  }

  /** Construct the sequence. */
  public A227141() {
    this(false);
  }
}
