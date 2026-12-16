package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325164 Heinz numbers of integer partitions with Durfee square of length 2.
 * @author Gregory Morse
 */
public class A325164 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325164() {
    super(false, p -> p.length >= 2 && p[1] >= 2 && (p.length == 2 || p[2] < 3));
  }
}
