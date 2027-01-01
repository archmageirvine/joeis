package irvine.oeis.a295;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A295389 Numbers whose sum of digits is squarefree.
 * @author Gregory Morse
 */
public class A295389 extends FilterSequence {

  /** Construct the sequence. */
  public A295389() {
    super(1, new A000027(), n -> Predicates.SQUARE_FREE.is(Functions.DIGIT_SUM.z(n)));
  }
}
