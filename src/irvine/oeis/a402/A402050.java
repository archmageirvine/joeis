package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A402050 Numbers whose number of divisors is not a 5-smooth number.
 * @author Gregory Morse
 */
public class A402050 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A402050() {
    super(1, n -> !Predicates.SMOOTH.is(5, Functions.SIGMA0.l(n)));
  }
}
