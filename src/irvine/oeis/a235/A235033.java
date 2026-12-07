package irvine.oeis.a235;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A235033 Numbers which are factored to a different set of primes in Z as to the irreducible polynomials in GF(2)[X].
 * GF(2)[X].
 * @author Gregory Morse
 */
public class A235033 extends FilterSequence {

  /** Construct the sequence. */
  public A235033() {
    super(1, new A000027(), n -> !BinaryPolynomialTransforms.sameFactors(n));
  }
}
