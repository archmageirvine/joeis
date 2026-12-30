package irvine.oeis.a257;

import irvine.oeis.PrependSequence;
import irvine.oeis.a086.A086395;

/**
 * A257553 Primes whose squares are not the sums of two consecutive nonsquares.
 * @author Gregory Morse
 */
public class A257553 extends PrependSequence {

  /** Construct the sequence. */
  public A257553() {
    super(1, new A086395(), 2);
  }
}
