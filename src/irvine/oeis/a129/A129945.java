package irvine.oeis.a129;

import irvine.oeis.prime.TruncatablePrimes;

/**
 * A129945 Left truncatable primes in base 9 (written in decimal form).
 * @author Gregory Morse
 */
public class A129945 extends TruncatablePrimes {

  /** Construct the sequence. */
  public A129945() {
    super(9, true, Output.VALUES);
  }
}
