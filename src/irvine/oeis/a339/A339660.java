package irvine.oeis.a339;

import irvine.oeis.LargestPartDivisorPartitions;

/**
 * A339660 Number of strict integer partitions of n with no 1's and a part divisible by all the other parts.
 * @author Gregory Morse
 */
public class A339660 extends LargestPartDivisorPartitions {

  /** Construct the sequence. */
  public A339660() {
    super(true, 2);
  }
}
