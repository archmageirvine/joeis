package irvine.oeis.a236;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A236838 Numbers whose binary representation encodes a polynomial over GF(2) with the property that at least one of its irreducible factors is encoded by a composite number.
 * of its irreducible factors is encoded by a composite number.
 * @author Gregory Morse
 */
public class A236838 extends FilterSequence {

  /** Construct the sequence. */
  public A236838() {
    super(1, new A000027(), n -> BinaryPolynomial.factor(n).keySet().stream().anyMatch(p -> !Predicates.PRIME.is(p)));
  }
}
