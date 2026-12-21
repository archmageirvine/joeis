package irvine.oeis.a107;

import irvine.oeis.FilterSequence;

/**
 * A107440 Prime numbers p such that p+6, p^2+6^2, p^4+6^4, p^8+6^8 are all primes.
 * @author Gregory Morse
 */
public class A107440 extends FilterSequence {

  /** Construct the sequence. */
  public A107440() {
    super(1, new A107441(), p -> p.pow(8).add(1679616).isProbablePrime());
  }
}
