package irvine.oeis.a241;

import irvine.oeis.base.SubsetSumDivisorThreshold;

/**
 * A241564 Number of 3-element subsets of {1,...,n} whose sum has more than 3 divisors.
 * @author Gregory Morse
 */
public class A241564 extends SubsetSumDivisorThreshold {

  /** Construct the sequence. */
  public A241564() {
    super(3, 3);
  }
}
