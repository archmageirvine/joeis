package irvine.oeis.a244;

import irvine.oeis.a002.A002145;
import irvine.oeis.a123.A123096;

/**
 * A244374 Primes which are the arithmetic mean of two consecutive primes of the form 4n+3.
 * @author Gregory Morse
 */
public class A244374 extends A123096 {

  /** Construct the sequence. */
  public A244374() {
    super(new A002145(), 2, PRIME);
  }
}
