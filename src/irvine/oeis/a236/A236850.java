package irvine.oeis.a236;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A236850 After 0 and 1, numbers n whose binary representation encodes such a polynomial over GF(2) that all its irreducible factors (their binary codes) are primes in N (terms of A091206).
 * irreducible factors (their binary codes) are primes in N (terms of A091206).
 * @author Gregory Morse
 */
public class A236850 extends FilterSequence {

  /** Construct the sequence. */
  public A236850() {
    super(1, new A001477(), n -> n.isZero() || BinaryPolynomial.factor(n).keySet().stream().allMatch(Predicates.PRIME::is));
  }
}
