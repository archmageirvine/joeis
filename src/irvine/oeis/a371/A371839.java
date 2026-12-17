package irvine.oeis.a371;

import irvine.oeis.PartitionPairConditions;

/**
 * A371839 Number of integer partitions of n with biquanimous multiplicities.
 * @author Gregory Morse
 */
public class A371839 extends PartitionPairConditions {

  /** Construct the sequence. */
  public A371839() {
    super(0, true, p -> balanced(p));
  }
}
