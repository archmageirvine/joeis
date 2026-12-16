package irvine.oeis.a349;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A349158 Heinz numbers of integer partitions with exactly one odd part.
 * @author Gregory Morse
 */
public class A349158 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A349158() {
    super(false, p -> odd(p) == 1);
  }
}
