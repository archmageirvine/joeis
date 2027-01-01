package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A225884 Triangular numbers whose binary and decimal reversals are also triangular numbers.
 * @author Gregory Morse
 */
public class A225884 extends FilterSequence {

  /** Construct the sequence. */
  public A225884() {
    super(1, new A000217(), n -> Predicates.TRIANGULAR.is(Functions.REVERSE.z(n)) && Predicates.TRIANGULAR.is(Functions.REVERSE.z(2, n)));
  }
}
