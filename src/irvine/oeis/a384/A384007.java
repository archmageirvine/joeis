package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A384007 Heinz numbers of non Look-and-Say section-sum partitions.
 * @author Gregory Morse
 */
public class A384007 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A384007() {
    super(false, p -> !DisjointPartitionRefinements.lookAndSay(p) && DisjointPartitionRefinements.sections(p, 1) != 0);
  }
}
