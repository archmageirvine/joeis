package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A242454 Triangular numbers T such that sum of digits of T is semiprime.
 * @author Gregory Morse
 */
public class A242454 extends FilterSequence {

  /** Construct the sequence. */
  public A242454() {
    super(1, new A000217(), n -> Predicates.SEMIPRIME.is(Functions.DIGIT_SUM.l(n)));
  }
}
