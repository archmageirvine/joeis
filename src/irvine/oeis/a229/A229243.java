package irvine.oeis.a229;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.recur.BlockSizePartitions;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A229243 Number A(n,k) of set partitions of {1,...,k*n} into sets of size at most n; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A229243 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A229243() {
    super(0, 0, 0, -1);
  }

  private final Map<Integer, BlockSizePartitions> mCounts = new HashMap<>();

  @Override
  public Z matrixElement(final int n, final int k) {
    return mCounts.computeIfAbsent(n, s -> new BlockSizePartitions(1, s, t -> true, false)).count(Math.multiplyExact(n, k));
  }
}
