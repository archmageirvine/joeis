package irvine.oeis.a229;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.recur.BlockSizePartitions;
import irvine.oeis.triangle.Triangle;

/**
 * A229223 Number G(n,k) of set partitions of {1,...,n} into sets of size at most k; triangle G(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A229223 extends Triangle {

  /** Construct the sequence. */
  public A229223() {
    super(0);
  }

  private final Map<Integer, BlockSizePartitions> mCounts = new HashMap<>();

  private Z atMost(final int n, final int k) {
    return mCounts.computeIfAbsent(k, key -> new BlockSizePartitions(1, key, t -> true, false)).count(n);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return atMost(n, k);
  }
}
