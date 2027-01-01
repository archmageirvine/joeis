package irvine.oeis.a108;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A108634 Semiprimes with ordered digits.
 * @author Gregory Morse
 */
public class A108634 extends FilterSequence {

  /** Construct the sequence. */
  public A108634() {
    super(1, new A001358(), n -> Predicates.DIGIT_NONDECREASING.is(n));
  }
}
