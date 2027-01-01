package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A117290 Numbers k for which the cototient k - phi(k) is a Fibonacci number.
 * @author Gregory Morse
 */
public class A117290 extends FilterSequence {

  /** Construct the sequence. */
  public A117290() {
    super(1, new A000027(), n -> Predicates.FIBONACCI.is(n.subtract(Functions.PHI.z(n))));
  }
}
