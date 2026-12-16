package irvine.oeis.a349;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A349157 Heinz numbers of integer partitions where the number of even parts is equal to the number of odd conjugate parts.
 * @author Gregory Morse
 */
public class A349157 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A349157() {
    super(true, p -> even(p) == alternating(p));
  }
}
