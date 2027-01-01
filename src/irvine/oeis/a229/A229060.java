package irvine.oeis.a229;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a000.A000040;

/**
 * A229060 Smallest of 13 consecutive primes whose sum is not a prime.
 * @author Gregory Morse
 */
public class A229060 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A229060() {
    super(1, new A000040(), new A229059());
  }
}
