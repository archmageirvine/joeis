package irvine.oeis.a342;

import irvine.oeis.PartitionComparisons;

/**
 * A342517 Number of strict integer partitions of n with strictly increasing first quotients.
 * @author Gregory Morse
 */
public class A342517 extends PartitionComparisons {

  /** Construct the sequence. */
  public A342517() {
    super(true, c -> c > 0);
  }
}
