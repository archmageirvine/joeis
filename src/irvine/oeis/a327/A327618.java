package irvine.oeis.a327;

import irvine.oeis.gf.NestedPartitions;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A327618 Number A(n,k) of parts in all k-times partitions of n; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A327618 extends SquareAntidiagonalArray {

  private static final NestedPartitions PARTITIONS = new NestedPartitions(false, NestedPartitions.Statistic.LEAVES);

  /** Construct the sequence. */
  public A327618() {
    super(0, PARTITIONS::at);
  }
}
