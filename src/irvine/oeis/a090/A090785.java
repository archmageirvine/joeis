package irvine.oeis.a090;

import irvine.oeis.PrimeSquareDifferences;

/**
 * A090785 Numbers that can be expressed as the difference of the squares of consecutive primes in just one way.
 * @author Gregory Morse
 */
public class A090785 extends PrimeSquareDifferences {

  /** Construct the sequence. */
  public A090785() {
    super(true, count -> count == 1 ? 1 : 0);
  }
}
