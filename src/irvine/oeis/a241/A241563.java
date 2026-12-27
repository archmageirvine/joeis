package irvine.oeis.a241;

import irvine.oeis.base.SubsetSumDivisorThreshold;

/**
 * A241563 Number of 3-element subsets of {1,...,n} whose sum has more than 2 divisors.
 * @author Gregory Morse
 */
public class A241563 extends SubsetSumDivisorThreshold {

  /** Construct the sequence. */
  public A241563() {
    super(3, 2);
  }
}
