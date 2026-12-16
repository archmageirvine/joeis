package irvine.oeis.a347;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A347452 Heinz numbers of integer partitions whose sum is 3/2 their length, rounded down.
 * @author Gregory Morse
 */
public class A347452 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A347452() {
    super(true, p -> sum(p) == 3 * p.length / 2);
  }
}
