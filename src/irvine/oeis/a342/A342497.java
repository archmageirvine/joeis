package irvine.oeis.a342;

import irvine.oeis.PartitionComparisons;

/**
 * A342497 Number of integer partitions of n with weakly increasing first quotients.
 * @author Gregory Morse
 */
public class A342497 extends PartitionComparisons {

  /** Construct the sequence. */
  public A342497() {
    super(false, c -> c >= 0);
  }
}
