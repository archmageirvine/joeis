package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129669 Right truncatable primes in base 3 (written in decimal form).
 * @author Georg Fischer
 */
public class A129669 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129669() {
    super(3, false, Output.VALUES);
  }
}
