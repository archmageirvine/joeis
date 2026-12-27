package irvine.oeis.a046;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.oeis.prime.FirstPrimeRun;

/**
 * A046186 Earliest sequence of 17 consecutive primes such that sum of digits of each one is also a prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A046186 extends FirstPrimeRun {

  private static final Fast PRIME = new Fast();

  /** Construct the sequence. */
  public A046186() {
    super(1, 17, p -> PRIME.isPrime(Functions.DIGIT_SUM.l(p)));
  }
}
