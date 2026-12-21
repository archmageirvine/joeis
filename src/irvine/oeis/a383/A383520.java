package irvine.oeis.a383;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A383520 Heinz numbers of section-sum partitions with distinct multiplicities (Wilf).
 * @author Gregory Morse
 */
public class A383520 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A383520() {
    super(true, p -> DisjointPartitionRefinements.wilf(p) && DisjointPartitionRefinements.sections(p, 1) != 0);
  }
}
