package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129671 Right truncatable primes in base 5 (written in decimal form).
 * @author Georg Fischer
 */
public class A129671 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129671() {
    super(5, false, Output.VALUES);
  }
}
