package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129672 Right truncatable primes in base 6 (written in decimal form).
 * @author Georg Fischer
 */
public class A129672 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129672() {
    super(6, false, Output.VALUES);
  }
}
