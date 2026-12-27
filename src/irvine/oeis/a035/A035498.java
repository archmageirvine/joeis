package irvine.oeis.a035;

import irvine.oeis.prime.FirstPrimeRun;

/**
 * A035498 Least largest sequence of consecutive primes (17) of form 4k+3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A035498 extends FirstPrimeRun {

  /** Construct the sequence. */
  public A035498() {
    super(1, 17, p -> p % 4 == 3);
  }
}
