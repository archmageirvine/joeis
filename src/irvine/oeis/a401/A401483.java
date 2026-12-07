package irvine.oeis.a401;

import irvine.oeis.a000.A000290;
import irvine.oeis.transform.RestrictedPrimeExponentSequence;

/**
 * A401483 Powerful numbers whose prime factorization exponents are all squares.
 * @author Gregory Morse
 */
public class A401483 extends RestrictedPrimeExponentSequence {

  /** Construct the sequence. */
  public A401483() {
    super(1, new A000290().skip(2));
  }
}
