package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A351131 Triangular numbers (A000217) whose second arithmetic derivative (A068346) is also a triangular number.
 * @author Gregory Morse
 */
public class A351131 extends FilterSequence {

  /** Construct the sequence. */
  public A351131() {
    super(1, new A000217(), n -> Predicates.TRIANGULAR.is(Functions.ARD.z(Functions.ARD.z(n))));
  }
}
