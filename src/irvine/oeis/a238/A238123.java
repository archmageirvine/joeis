package irvine.oeis.a238;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.partition.SmallestRowTableaux;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A238123 Triangle read by rows: T(n,k) gives the number of ballot sequences of length n having k largest parts, n &gt;= k &gt;= 0.
 * @author Gregory Morse
 */
public class A238123 extends BaseTriangle {
  private int mN = -1;
  private Z[] mRow;

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k < 0 || k > n) {
      return Z.ZERO;
    }
    if (n != mN) {
      mN = n;
      mRow = new Z[n + 1];
      Arrays.fill(mRow, Z.ZERO);
      if (n == 0) {
        mRow[0] = Z.ONE;
      } else {
        final Z factorial = Functions.FACTORIAL.z(n);
        final IntegerPartition partitions = new IntegerPartition(n);
        int[] p;
        while ((p = partitions.next()) != null) {
          final int length = p[p.length - 1];
          mRow[length] = mRow[length].add(SmallestRowTableaux.tableaux(p, factorial));
        }
      }
    }
    return mRow[k];
  }
}
