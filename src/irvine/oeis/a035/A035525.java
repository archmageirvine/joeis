package irvine.oeis.a035;

import irvine.oeis.prime.FirstPrimeRun;

/**
 * A035525 24 consecutive primes of form 4k+1.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A035525 extends FirstPrimeRun {

  /** Construct the sequence. */
  public A035525() {
    super(1, 24, p -> p % 4 == 1);
  }
}
