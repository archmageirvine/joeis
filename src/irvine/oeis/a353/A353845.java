package irvine.oeis.a353;

import irvine.oeis.PartitionRunStatistics;

/**
 * A353845 Number of integer partitions of n such that if you repeatedly take the multiset of run-sums (or condensation), you eventually reach an empty set or singleton.
 * @author Gregory Morse
 */
public class A353845 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A353845() {
    super(0, true, p -> singleton(p));
  }
}
