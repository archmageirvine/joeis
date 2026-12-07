package irvine.oeis.a235;

import irvine.math.predicate.Predicates;
import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A235036 Nonprime numbers which are factored to the same set of primes in Z as to the irreducible polynomials in GF(2)[X].
 * GF(2)[X].
 * @author Gregory Morse
 */
public class A235036 extends FilterSequence {

  /** Construct the sequence. */
  public A235036() {
    super(0, new A000027(), n -> !Predicates.PRIME.is(n) && BinaryPolynomialTransforms.sameFactors(n));
  }
}
