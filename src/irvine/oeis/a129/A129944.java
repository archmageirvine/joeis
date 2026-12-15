package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129944 Left truncatable primes in base 8 (written in decimal form).
 * @author Gregory Morse
 */
public class A129944 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129944() {
    super(8, true, Output.VALUES);
  }
}
