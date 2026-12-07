package irvine.oeis.a236;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A236839 Numbers that occur as results of downward remultiplication (N -&gt; GF(2)[X]) of some number and have at least one irreducible polynomial factor encoded by a composite number.
 * least one irreducible polynomial factor encoded by a composite number.
 * @author Gregory Morse
 */
public class A236839 extends FilterSequence {

  /** Construct the sequence. */
  public A236839() {
    super(1, new A236841(),
      n -> !n.isZero() && BinaryPolynomial.factor(n).keySet().stream().anyMatch(p -> !Predicates.PRIME.is(p)));
  }
}
