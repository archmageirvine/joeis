package irvine.oeis.a235;

import irvine.math.predicate.Predicates;
import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A235039 Odd numbers which are factored to the same set of primes in Z as to the irreducible polynomials in GF(2)[X]; odd terms of A235036.
 * GF(2)[X]; odd terms of A235036.
 * @author Gregory Morse
 */
public class A235039 extends FilterSequence {

  /** Construct the sequence. */
  public A235039() {
    super(0, new A000027(), n -> n.isOdd() && !Predicates.PRIME.is(n) && BinaryPolynomialTransforms.sameFactors(n));
  }
}
