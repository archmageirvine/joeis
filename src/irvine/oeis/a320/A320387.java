package irvine.oeis.a320;

import irvine.oeis.PartitionGapSequence;

/**
 * A320387 Number of partitions of n into distinct parts such that the successive differences of consecutive parts are nonincreasing, and first difference &lt;= first part.
 * are nonincreasing, and first difference &lt;= first part.
 * @author Gregory Morse
 */
public class A320387 extends PartitionGapSequence {

  /** Construct the sequence. */
  public A320387() {
    super(Gaps.DECREASING_AT_MOST_FIRST);
  }
}
