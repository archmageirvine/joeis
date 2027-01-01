package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A118692 Semiprimes for which the multiplicative digital root is also a semiprime.
 * @author Gregory Morse
 */
public class A118692 extends FilterSequence {

  /** Construct the sequence. */
  public A118692() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(Functions.DIGIT_PRODUCT_ROOT.l(n)));
  }
}
