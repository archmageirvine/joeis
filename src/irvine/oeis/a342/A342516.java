package irvine.oeis.a342;

import irvine.oeis.PartitionComparisons;

/**
 * A342516 Number of strict integer partitions of n with weakly increasing first quotients.
 * @author Gregory Morse
 */
public class A342516 extends PartitionComparisons {

  /** Construct the sequence. */
  public A342516() {
    super(true, c -> c >= 0);
  }
}
