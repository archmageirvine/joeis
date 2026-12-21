package irvine.oeis.a383;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A383712 Heinz numbers of integer partitions with distinct multiplicities (Wilf) and distinct 0-appended differences.
 * @author Gregory Morse
 */
public class A383712 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A383712() {
    super(true, p -> A383531.wilf(p) && distinct(differences(p, true)));
  }
}
