package irvine.oeis.a327;

import irvine.oeis.gf.NestedPartitions;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A327622 Number A(n,k) of parts in all k-times partitions of n into distinct parts; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A327622 extends SquareAntidiagonalArray {

  private static final NestedPartitions PARTITIONS = new NestedPartitions(true, NestedPartitions.Statistic.LEAVES);

  /** Construct the sequence. */
  public A327622() {
    super(0, PARTITIONS::at);
  }
}
