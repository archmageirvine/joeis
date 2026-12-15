package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129943 Left truncatable primes in base 7 (written in decimal form).
 * @author Georg Fischer
 */
public class A129943 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129943() {
    super(7, true, Output.VALUES);
  }
}
