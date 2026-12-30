package irvine.oeis.a267;

import irvine.oeis.RunningCountSequence;
import irvine.oeis.a080.A080148;

/**
 * A267098 a(n) = number of 4k+3 primes among first n primes; least monotonic left inverse of A080148.
 * @author Gregory Morse
 */
public class A267098 extends RunningCountSequence {

  /** Construct the sequence. */
  public A267098() {
    super(1, () -> new A080148());
  }
}
