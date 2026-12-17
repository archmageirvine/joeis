package irvine.oeis.a303;

import irvine.oeis.PartitionPairConditions;

/**
 * A303139 Number of integer partitions of n with at least two but not all parts having a common divisor greater than 1.
 * @author Gregory Morse
 */
public class A303139 extends PartitionPairConditions {

  /** Construct the sequence. */
  public A303139() {
    super(1, false, p -> partialGcd(p));
  }
}
