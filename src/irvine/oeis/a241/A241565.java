package irvine.oeis.a241;

import irvine.oeis.base.SubsetSumDivisorThreshold;

/**
 * A241565 Number of 3-element subsets of {1,...,n} whose sum has more than 4 divisors.
 * @author Gregory Morse
 */
public class A241565 extends SubsetSumDivisorThreshold {

  /** Construct the sequence. */
  public A241565() {
    super(3, 4);
  }
}
