package irvine.oeis.a365;

import irvine.oeis.partition.SubsetLinearCombinationCounts;

/**
 * A365006 Number of strict integer partitions of n such that no part can be written as a (strictly) positive linear combination of the others.
 * @author Gregory Morse
 */
public class A365006 extends SubsetLinearCombinationCounts {

  /** Construct the sequence. */
  public A365006() {
    super(Count.STRICT_PARTITION);
  }
}
