package irvine.oeis.a104;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A104523 Numbers that are neither Fibonacci nor Lucas numbers.
 * @author Gregory Morse
 */
public class A104523 extends FilterSequence {

  /** Construct the sequence. */
  public A104523() {
    super(1, new A000027(), n -> !Predicates.FIBONACCI.is(n) && !Predicates.LUCAS.is(n));
  }
}
