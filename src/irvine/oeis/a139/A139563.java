package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A139563 Fibonacci numbers whose digit sum is a Lucas number.
 * @author Gregory Morse
 */
public class A139563 extends FilterSequence {

  /** Construct the sequence. */
  public A139563() {
    super(1, new A000045(), (k, n) -> k > 1 && Predicates.LUCAS.is(Functions.DIGIT_SUM.l(n)));
  }
}
