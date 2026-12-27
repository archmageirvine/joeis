package irvine.oeis.a155;

import irvine.factor.prime.Fast;
import irvine.oeis.a124.A124673;

/**
 * A155045 Primes with distinct odd digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A155045 extends A124673 {

  /** Construct the sequence. */
  public A155045() {
    super(0b1010101010, new Fast()::isPrime);
  }
}
