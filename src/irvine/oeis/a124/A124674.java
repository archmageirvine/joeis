package irvine.oeis.a124;

import irvine.factor.prime.Fast;

/**
 * A124674 Primes with distinct prime digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A124674 extends A124673 {

  /** Construct the sequence. */
  public A124674() {
    super(0b10101100, new Fast()::isPrime);
  }
}
