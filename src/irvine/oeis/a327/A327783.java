package irvine.oeis.a327;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A327783 Heinz numbers of integer partitions whose LCM is a multiple of their sum.
 * @author Gregory Morse
 */
public class A327783 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A327783() {
    super(false, p -> lcm(p) % sum(p) == 0);
  }
}
