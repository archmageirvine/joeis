package irvine.oeis.a371;

import irvine.oeis.PartitionPairConditions;

/**
 * A371840 Number of integer partitions of n with non-biquanimous multiplicities.
 * @author Gregory Morse
 */
public class A371840 extends PartitionPairConditions {

  /** Construct the sequence. */
  public A371840() {
    super(0, false, p -> !balanced(p));
  }
}
