package irvine.oeis.a353;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A353317 Heinz numbers of integer partitions that have a fixed point and a conjugate fixed point (counted by A188674).
 * @author Gregory Morse
 */
public class A353317 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A353317() {
    super(false, p -> fixed(p) && fixed(dual(p)));
  }
}
