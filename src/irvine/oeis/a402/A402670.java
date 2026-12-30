package irvine.oeis.a402;

import irvine.oeis.FilterSequence;
import irvine.oeis.a072.A072357;

/**
 * A402670 Even cubefree nonsquares whose factorization into a product of primes contains exactly one square.
 * @author Gregory Morse
 */
public class A402670 extends FilterSequence {

  /** Construct the sequence. */
  public A402670() {
    super(1, new A072357(), EVEN);
  }
}
