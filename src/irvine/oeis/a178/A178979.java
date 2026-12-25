package irvine.oeis.a178;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.recur.BlockSizePartitions;
import irvine.oeis.triangle.Triangle;

/**
 * A178979 Triangular array read by rows: T(n,k) is the number of set partitions of {1,2,...,n} in which the shortest block has length k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A178979 extends Triangle {

  /** Construct the sequence. */
  public A178979() {
    super(1);
  }

  private final Map<Integer, BlockSizePartitions> mCounts = new HashMap<>();

  private Z atLeast(final int n, final int k) {
    return mCounts.computeIfAbsent(k, key -> new BlockSizePartitions(key, Integer.MAX_VALUE, t -> true, false)).count(n);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final int weight = n + 1;
    return atLeast(weight, k + 1).subtract(atLeast(weight, k + 2));
  }
}
