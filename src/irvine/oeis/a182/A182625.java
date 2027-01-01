package irvine.oeis.a182;

import irvine.math.predicate.Predicates;
import irvine.math.z.Fibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A182625 Numbers n for which Fibonacci(n) mod n is a Fibonacci number.
 * @author Gregory Morse
 */
public class A182625 extends FilterSequence {

  /** Construct the sequence. */
  public A182625() {
    super(1, new A000027(), n -> Predicates.FIBONACCI.is(Fibonacci.fibonacci(n, n)));
  }
}
