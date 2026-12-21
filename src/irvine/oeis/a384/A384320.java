package irvine.oeis.a384;

import java.util.Arrays;

import irvine.oeis.DisjointPartitionRefinements;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A384320 Heinz numbers of integer partitions whose distinct parts are maximally refined.
 * @author Gregory Morse
 */
public class A384320 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A384320() {
    super(true, p -> DisjointPartitionRefinements.count(Arrays.stream(p).distinct().toArray(), 2) == 1);
  }
}
