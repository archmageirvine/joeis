package irvine.oeis.a353;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A353316 Heinz numbers of integer partitions that have a fixed point but whose conjugate does not (counted by A118199).
 * @author Gregory Morse
 */
public class A353316 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A353316() {
    super(false, p -> fixed(p) && !fixed(dual(p)));
  }
}
