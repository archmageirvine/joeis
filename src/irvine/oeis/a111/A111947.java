package irvine.oeis.a111;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A111947 Admirable Harshad numbers.
 * @author Gregory Morse
 */
public class A111947 extends FilterSequence {

  /** Construct the sequence. */
  public A111947() {
    super(1, new A111592(), n -> Predicates.HARSHAD.is(n));
  }
}
