package irvine.oeis.a349;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A349150 Heinz numbers of integer partitions with at most one odd part.
 * @author Gregory Morse
 */
public class A349150 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A349150() {
    super(true, p -> odd(p) <= 1);
  }
}
