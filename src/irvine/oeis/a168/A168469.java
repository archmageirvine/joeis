package irvine.oeis.a168;

import irvine.oeis.PrimeSquareDifferences;

/**
 * A168469 Numbers of the form p^2 - q^2, p, q primes, p &gt; q, with repetitions.
 * @author Gregory Morse
 */
public class A168469 extends PrimeSquareDifferences {

  /** Construct the sequence. */
  public A168469() {
    super(false, count -> count);
  }
}
