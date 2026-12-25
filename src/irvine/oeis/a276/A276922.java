package irvine.oeis.a276;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.recur.BlockSizePartitions;
import irvine.oeis.triangle.Triangle;

/**
 * A276922 Number T(n,k) of ordered set partitions of [n] where the maximal block size equals k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A276922 extends Triangle {

  /** Construct the sequence. */
  public A276922() {
    super(0);
  }

  private final Map<Integer, BlockSizePartitions> mCounts = new HashMap<>();

  private Z atMost(final int n, final int k) {
    return mCounts.computeIfAbsent(k, key -> new BlockSizePartitions(1, key, t -> true, true)).count(n);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final Z first = atMost(n, k);
    return k == 0 ? first : first.subtract(atMost(n, k - 1));
  }
}
