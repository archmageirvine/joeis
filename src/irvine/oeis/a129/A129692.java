package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129692 Right truncatable primes in base 8 (written in decimal form).
 * @author Gregory Morse
 */
public class A129692 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129692() {
    super(8, false, Output.VALUES);
  }
}
