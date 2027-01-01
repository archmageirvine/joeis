package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A118488 Squares for which the sum of the digits is a triangular number.
 * @author Gregory Morse
 */
public class A118488 extends FilterSequence {

  /** Construct the sequence. */
  public A118488() {
    super(1, new A000290(), n -> Predicates.TRIANGULAR.is(Functions.DIGIT_SUM.z(n)));
  }
}
