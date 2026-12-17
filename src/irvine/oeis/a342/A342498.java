package irvine.oeis.a342;

import irvine.oeis.PartitionComparisons;

/**
 * A342498 Number of integer partitions of n with strictly increasing first quotients.
 * @author Gregory Morse
 */
public class A342498 extends PartitionComparisons {

  /** Construct the sequence. */
  public A342498() {
    super(false, c -> c > 0);
  }
}
