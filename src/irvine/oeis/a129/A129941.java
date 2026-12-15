package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129941 Left truncatable primes in base 5 (written in decimal form).
 * @author Georg Fischer
 */
public class A129941 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129941() {
    super(5, true, Output.VALUES);
  }
}
