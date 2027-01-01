package irvine.oeis.a384;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a385.A385001;

/**
 * A384999 Irregular triangle read by rows: T(n,k) is the total number of partitions of all numbers &lt;= n with k designated summands, n &gt;= 0, 0 &lt;= k &lt;= A003056(n).
 * @author Gregory Morse
 */
public class A384999 extends A385001 {

  private final List<List<Z>> mSums = new ArrayList<>();

  @Override
  public Z triangleElement(final int n, final int k) {
    while (mSums.size() <= k) {
      mSums.add(new ArrayList<>());
    }
    final List<Z> column = mSums.get(k);
    while (column.size() <= n) {
      final int i = column.size();
      column.add(super.triangleElement(i, k).add(i == 0 ? Z.ZERO : column.get(i - 1)));
    }
    return column.get(n);
  }
}
