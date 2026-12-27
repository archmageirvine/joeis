package irvine.oeis.a241;

import irvine.oeis.base.SubsetSumDivisorThreshold;

/**
 * A241567 Number of 2-element subsets of {1,...,n} whose sum has more than 3 divisors.
 * @author Gregory Morse
 */
public class A241567 extends SubsetSumDivisorThreshold {

  /** Construct the sequence. */
  public A241567() {
    super(2, 3);
  }
}
