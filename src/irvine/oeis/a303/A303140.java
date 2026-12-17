package irvine.oeis.a303;

import irvine.oeis.PartitionPairConditions;

/**
 * A303140 Number of strict integer partitions of n with at least two but not all parts having a common divisor greater than 1.
 * @author Gregory Morse
 */
public class A303140 extends PartitionPairConditions {

  /** Construct the sequence. */
  public A303140() {
    super(1, false, p -> strict(p) && partialGcd(p));
  }
}
