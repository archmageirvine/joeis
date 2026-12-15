package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129673 Right truncatable primes in base 7 (written in decimal form).
 * @author Georg Fischer
 */
public class A129673 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129673() {
    super(7, false, Output.VALUES);
  }
}
