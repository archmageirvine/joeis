package irvine.oeis.a107;

import irvine.oeis.FilterSequence;

/**
 * A107441 Prime numbers p such that p+6, p^2+6^2, p^4+6^4 are all primes.
 * @author Gregory Morse
 */
public class A107441 extends FilterSequence {

  /** Construct the sequence. */
  public A107441() {
    super(1, new A107442(), p -> p.pow(4).add(1296).isProbablePrime());
  }
}
