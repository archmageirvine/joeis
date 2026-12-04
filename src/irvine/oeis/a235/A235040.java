package irvine.oeis.a235;

import irvine.math.predicate.Predicates;
import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A235040 After 1, composite odd numbers, whose prime divisors, when multiplied together without carry-bits (as codes for GF(2)[X]-polynomials, with A048720), yield the same number back.
 * codes for GF(2)[X]-polynomials, with A048720), yield the same number back.
 * @author Gregory Morse
 */
public class A235040 extends FilterSequence {

  /** Construct the sequence. */
  public A235040() {
    super(0, new A000027(), n -> n.isOdd() && !Predicates.PRIME.is(n) && BinaryPolynomialTransforms.carrylessProduct(n).equals(n));
  }
}
