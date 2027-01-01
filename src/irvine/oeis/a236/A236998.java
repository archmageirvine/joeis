package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A236998 a(n) = |{0 &lt; k &lt; n/2: phi(k)*phi(n-k) is a square}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236998 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A236998() {
    super(Functions.PHI::l, Functions.PHI::l, n -> (n - 1) / 2, (a, b) -> a * b,
      m -> Predicates.SQUARE.is(m), false);
  }
}
