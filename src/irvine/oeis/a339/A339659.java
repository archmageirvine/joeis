package irvine.oeis.a339;

import java.util.Arrays;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A339659 Irregular triangle read by rows where T(n,k) is the number of graphical partitions of 2n into k parts, 0 &lt;= k &lt;= 2n.
 * @author Gregory Morse
 */
public class A339659 extends BaseTriangle {

  private int mN = -1;
  private Z[] mCounts;

  /** Construct the sequence. */
  public A339659() {
    super(0, 0, 0, n -> 2 * n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n != mN) {
      mN = n;
      mCounts = new Z[2 * n + 1];
      Arrays.fill(mCounts, Z.ZERO);
      final IntegerPartition partitions = new IntegerPartition(2 * n);
      int[] parts;
      while ((parts = partitions.next()) != null) {
        if (GraphicalPartition.matches(parts, Kind.SIMPLE)) {
          mCounts[parts.length] = mCounts[parts.length].add(1);
        }
      }
    }
    return mCounts[k];
  }
}
