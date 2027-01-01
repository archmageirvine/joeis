package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A094873 n! has a triangular number of digits.
 * @author Gregory Morse
 */
public class A094873 extends FilterSequence {

  /** Construct the sequence. */
  public A094873() {
    super(0, new A001477(), k -> Predicates.TRIANGULAR.is(Functions.DIGIT_LENGTH.i(Functions.FACTORIAL.z(k))));
  }
}
