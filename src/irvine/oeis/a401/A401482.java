package irvine.oeis.a401;

import irvine.oeis.a000.A000225;
import irvine.oeis.transform.RestrictedPrimeExponentSequence;

/**
 * A401482 Powerful numbers whose number of divisors is a power of 2.
 * @author Gregory Morse
 */
public class A401482 extends RestrictedPrimeExponentSequence {

  /** Construct the sequence. */
  public A401482() {
    super(1, new A000225().skip(2));
  }
}
