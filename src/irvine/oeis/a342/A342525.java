package irvine.oeis.a342;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A342525 Heinz numbers of integer partitions with strictly decreasing first quotients.
 * @author Gregory Morse
 */
public class A342525 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A342525() {
    super(true, p -> ratios(p, -1, true));
  }
}
