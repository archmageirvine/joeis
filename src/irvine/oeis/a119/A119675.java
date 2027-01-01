package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A119675 Natural numbers n such that the number of prime factors of n (counted with multiplicity) is a Fibonacci number.
 * @author Gregory Morse
 */
public class A119675 extends FilterSequence {

  /** Construct the sequence. */
  public A119675() {
    super(1, new A000027().skip(1), k -> Predicates.FIBONACCI.is(Functions.BIG_OMEGA.i(k)));
  }
}
