package irvine.oeis.a244;

import irvine.oeis.a002.A002144;
import irvine.oeis.a123.A123096;

/**
 * A244092 Primes which are the arithmetic mean of two consecutive primes of the form 4n + 1.
 * @author Gregory Morse
 */
public class A244092 extends A123096 {

  /** Construct the sequence. */
  public A244092() {
    super(new A002144(), 2, PRIME);
  }
}
