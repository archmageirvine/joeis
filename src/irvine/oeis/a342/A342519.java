package irvine.oeis.a342;

import irvine.oeis.PartitionComparisons;

/**
 * A342519 Number of strict integer partitions of n with weakly decreasing first quotients.
 * @author Gregory Morse
 */
public class A342519 extends PartitionComparisons {

  /** Construct the sequence. */
  public A342519() {
    super(true, c -> c <= 0);
  }
}
