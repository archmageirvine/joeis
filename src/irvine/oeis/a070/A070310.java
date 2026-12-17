package irvine.oeis.a070;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A070310 Numbers m such that the sum of its aliquot parts and the number of its divisors are both perfect numbers.
 * @author Georg Fischer
 */
public class A070310 extends FilterSequence {

  /** Construct the sequence. */
  public A070310() {
    super(1, new A000027(), n -> Predicates.PERFECT.is(Functions.SIGMA0.z(n)) && Predicates.PERFECT.is(Functions.SIGMA1.z(n).subtract(n)));
  }
}
