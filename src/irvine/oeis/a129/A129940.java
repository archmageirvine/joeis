package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129940 Left truncatable primes in base 4 (written in decimal form).
 * @author Georg Fischer
 */
public class A129940 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129940() {
    super(4, true, Output.VALUES);
  }
}
