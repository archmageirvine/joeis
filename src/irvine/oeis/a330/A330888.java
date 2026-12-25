package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.ProgressionPartitionRows;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A330888 Irregular triangle read by rows: T(n,k) is the number of parts in the partition of n into k consecutive parts that differ by 3, n &gt;= 1, k &gt;= 1, and the first element of column k is in the row that is the k-th pentagonal number (A000326).
 * @author Gregory Morse
 */
public class A330888 extends BaseTriangle {
  /** Construct the sequence. */
  public A330888() {
    super(1, 1, 1, n -> (1 + Functions.SQRT.i(24L * (n + 1) + 1)) / 6);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return ProgressionPartitionRows.first(n, k, 3) == 0 ? Z.ZERO : Z.valueOf(k);
  }
}
