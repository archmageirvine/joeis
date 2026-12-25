package irvine.oeis.a275;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.BlockSizePartitions;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A275422 Number A(n,k) of set partitions of [n] such that k is a multiple of each block size; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A275422 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A275422() {
    super(0, 0, 0, -1);
  }

  private final Map<Integer, BlockSizePartitions> mCounts = new HashMap<>();

  @Override
  public Z matrixElement(final int n, final int k) {
    return k == 0 ? Functions.BELL.z(n) : mCounts.computeIfAbsent(k,
      d -> new BlockSizePartitions(1, d, t -> d % t == 0, false)).count(n);
  }
}
