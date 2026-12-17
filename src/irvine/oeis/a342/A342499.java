package irvine.oeis.a342;

import irvine.oeis.PartitionComparisons;

/**
 * A342499 Number of integer partitions of n with strictly decreasing first quotients.
 * @author Gregory Morse
 */
public class A342499 extends PartitionComparisons {

  /** Construct the sequence. */
  public A342499() {
    super(false, c -> c < 0);
  }
}
