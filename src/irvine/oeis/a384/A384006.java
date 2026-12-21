package irvine.oeis.a384;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A384006 Heinz numbers of Look-and-Say partitions without distinct multiplicities (non Wilf).
 * @author Gregory Morse
 */
public class A384006 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A384006() {
    super(false, p -> !DisjointPartitionRefinements.wilf(p) && DisjointPartitionRefinements.lookAndSay(p));
  }
}
