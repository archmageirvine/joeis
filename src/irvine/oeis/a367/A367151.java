package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A367151 Primes whose reversals are triprimes.
 * @author Gregory Morse
 */
public class A367151 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A367151() {
    super(1, p -> Functions.BIG_OMEGA.i(Functions.REVERSE.z(p)) == 3);
  }
}
