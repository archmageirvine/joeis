package irvine.oeis.a035;

import irvine.oeis.prime.FirstPrimeRun;

/**
 * A035518 20 consecutive primes of the form 4k+3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A035518 extends FirstPrimeRun {

  /** Construct the sequence. */
  public A035518() {
    super(1, 20, p -> p % 4 == 3);
  }
}
