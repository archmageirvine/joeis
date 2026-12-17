package irvine.oeis.a342;

import irvine.oeis.PartitionComparisons;

/**
 * A342496 Number of integer partitions of n with constant (equal) first quotients.
 * @author Gregory Morse
 */
public class A342496 extends PartitionComparisons {

  /** Construct the sequence. */
  public A342496() {
    super(false, c -> c == 0);
  }
}
