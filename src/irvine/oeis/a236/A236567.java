package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A236567 a(n) = |{0 &lt; k &lt; n - 2: k + phi(n-k)/2 is a square}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236567 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A236567() {
    super(k -> k, Functions.PHI::l, n -> n - 3, (a, b) -> a + b / 2,
      m -> Predicates.SQUARE.is(m), true);
  }
}
