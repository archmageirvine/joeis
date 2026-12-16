package irvine.oeis.a319;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A319333 Heinz numbers of integer partitions whose sum is equal to their LCM.
 * @author Gregory Morse
 */
public class A319333 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A319333() {
    super(false, p -> sum(p) == lcm(p));
  }
}
