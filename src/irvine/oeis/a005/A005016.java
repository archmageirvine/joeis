package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A005016 Certain subgraphs of a directed graph.
 * @author Sean A. Irvine
 */
public class A005016 extends Sequence0 {

  private Z[] mRow = new Z[0];

  @Override
  public Z next() {
    final Z[] row = new Z[mRow.length + 1];
    row[0] = mRow.length == 0 ? Z.ONE : Z.ZERO;
    Z sum = row[0];
    Z p = Z.ONE;
    for (int k = 1; k < row.length; ++k) {
      // The k-th summand gains a factor x*(2^k-1)/(1+(2^k-2)*x).
      p = p.multiply2();
      final Z same = k < mRow.length ? mRow[k] : Z.ZERO;
      row[k] = mRow[k - 1].multiply(p.subtract(1)).subtract(same.multiply(p.subtract(2)));
      sum = sum.add(row[k]);
    }
    mRow = row;
    return sum;
  }
}
