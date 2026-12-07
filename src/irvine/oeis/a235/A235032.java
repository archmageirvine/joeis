package irvine.oeis.a235;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A235032 Numbers which are factored to the same set of primes in Z as to the binary codes of irreducible polynomials in GF(2)[X].
 * polynomials in GF(2)[X].
 * @author Gregory Morse
 */
public class A235032 extends FilterSequence {

  /** Construct the sequence. */
  public A235032() {
    super(1, new A001477(), BinaryPolynomialTransforms::sameFactors);
  }
}
