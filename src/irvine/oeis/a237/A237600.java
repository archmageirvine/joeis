package irvine.oeis.a237;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A237600 Right-truncatable primes in base 16.
 * @author Gregory Morse
 */
public class A237600 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A237600() {
    super(16, false, Output.VALUES);
  }
}
