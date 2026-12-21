package irvine.oeis.a371;

import java.util.stream.IntStream;

import irvine.math.partition.BlockSumDistribution;
import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A371788 Triangle read by rows where T(n,k) is the number of set partitions of {1..n} with exactly k distinct block-sums.
 * @author Gregory Morse
 */
public class A371788 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    return new BlockSumDistribution(IntStream.rangeClosed(1, n).toArray()).counts();
  }
}
