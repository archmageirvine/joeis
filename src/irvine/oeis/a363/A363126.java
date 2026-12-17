package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticRows;

/**
 * A363126 Irregular triangle read by rows where T(n,k) is the number of integer partitions of n with k non-modes, all 0's removed.
 * @author Gregory Morse
 */
public class A363126 extends PartitionStatisticRows {

  /** Construct the sequence. */
  public A363126() {
    super(0, 0, true, p -> nonModes(p, true));
  }
}
