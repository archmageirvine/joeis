package irvine.oeis.a389;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A389599 Heinz numbers of integer partitions whose first differences are not all distinct.
 * @author Gregory Morse
 */
public class A389599 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A389599() {
    super(false, p -> !distinct(differences(p, false)));
  }
}
