package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129942 Left truncatable primes in base 6 (written in decimal form).
 * @author Gregory Morse
 */
public class A129942 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129942() {
    super(6, true, Output.VALUES);
  }
}
