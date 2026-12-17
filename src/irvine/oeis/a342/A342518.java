package irvine.oeis.a342;

import irvine.oeis.PartitionComparisons;

/**
 * A342518 Number of strict integer partitions of n with strictly decreasing first quotients.
 * @author Gregory Morse
 */
public class A342518 extends PartitionComparisons {

  /** Construct the sequence. */
  public A342518() {
    super(true, c -> c < 0);
  }
}
