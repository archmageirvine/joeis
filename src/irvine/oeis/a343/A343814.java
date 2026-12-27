package irvine.oeis.a343;

import irvine.oeis.FilterSequence;

/**
 * A343814 Primes in A343812.
 * @author Gregory Morse
 */
public class A343814 extends FilterSequence {

  /** Construct the sequence. */
  public A343814() {
    super(1, new A343812(), t -> t.isProbablePrime());
  }
}
