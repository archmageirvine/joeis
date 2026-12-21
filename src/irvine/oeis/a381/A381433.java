package irvine.oeis.a381;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A381433 Heinz numbers of non section-sum partitions. Complement of A381431.
 * @author Gregory Morse
 */
public class A381433 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A381433() {
    super(false, p -> DisjointPartitionRefinements.sections(p, 1) == 0);
  }
}
