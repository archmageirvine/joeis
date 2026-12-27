package irvine.oeis.a098;

import irvine.oeis.FilterSequence;
import irvine.oeis.a024.A024450;

/**
 * A098562 Primes that are the sum of the squares of the first k primes for some k.
 * @author Gregory Morse
 */
public class A098562 extends FilterSequence {

  /** Construct the sequence. */
  public A098562() {
    super(1, new A024450(), t -> t.isProbablePrime());
  }
}
