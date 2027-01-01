package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A136186 Primes whose decimal and binary reversal are both prime.
 * @author Gregory Morse
 */
public class A136186 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A136186() {
    super(1, p -> Functions.REVERSE.z(p).isProbablePrime() && Functions.REVERSE.z(2, p).isProbablePrime());
  }
}
