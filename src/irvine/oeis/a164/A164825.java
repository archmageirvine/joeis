package irvine.oeis.a164;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A164825 Fibonacci numbers in which the difference between the largest digit and the smallest digit is a prime.
 * @author Gregory Morse
 */
public class A164825 extends FilterSequence {

  /** Construct the sequence. */
  public A164825() {
    super(1, new A000045(), n -> Predicates.PRIME.is(Functions.DIGIT_MAX.i(n) - Functions.DIGIT_MIN.i(n)));
  }
}
