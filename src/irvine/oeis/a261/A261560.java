package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A261560 Semiprimes sp such that (sum of digits of (sp)) + (product of digits of (sp)) is also semiprime.
 * @author Gregory Morse
 */
public class A261560 extends FilterSequence {

  /** Construct the sequence. */
  public A261560() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(Functions.DIGIT_PRODUCT.z(n).add(Functions.DIGIT_SUM.l(n))));
  }
}
