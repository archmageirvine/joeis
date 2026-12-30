package irvine.oeis.a402;

import irvine.oeis.FilterSequence;
import irvine.oeis.a072.A072357;

/**
 * A402671 Odd cubefree nonsquares whose factorization into a product of primes contains exactly one square.
 * @author Gregory Morse
 */
public class A402671 extends FilterSequence {

  /** Construct the sequence. */
  public A402671() {
    super(1, new A072357(), ODD);
  }
}
