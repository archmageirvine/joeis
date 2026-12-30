package irvine.oeis.a267;

import irvine.oeis.RunningCountSequence;
import irvine.oeis.a080.A080147;

/**
 * A267097 a(n) = number of 4k+1 primes among first n primes; least monotonic left inverse of A080147.
 * @author Gregory Morse
 */
public class A267097 extends RunningCountSequence {

  /** Construct the sequence. */
  public A267097() {
    super(1, () -> new A080147());
  }
}
