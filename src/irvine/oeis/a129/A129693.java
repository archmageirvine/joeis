package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129693 Right truncatable primes in base 9 (written in decimal form).
 * @author Georg Fischer
 */
public class A129693 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129693() {
    super(9, false, Output.VALUES);
  }
}
