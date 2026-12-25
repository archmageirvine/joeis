package irvine.oeis.a327;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A327775 Heinz numbers of integer partitions whose LCM is twice their sum.
 * @author Gregory Morse
 */
public class A327775 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A327775() {
    super(false, p -> lcm(p) == 2 * sum(p));
  }
}
