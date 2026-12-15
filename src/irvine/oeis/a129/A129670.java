package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129670 Right truncatable primes in base 4 (written in decimal form).
 * @author Georg Fischer
 */
public class A129670 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129670() {
    super(4, false, Output.VALUES);
  }
}
