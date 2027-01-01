package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A236511 a(n) = |{0 &lt; k &lt; n: p = 3*phi(k) + phi(n-k) - 1, p + 2, p + 6 and p + 8 are all prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236511 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A236511() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n - 1, (a, b) -> 3 * a + b - 1,
      m -> Predicates.PRIME.is(m) && Predicates.PRIME.is(m + 2) && Predicates.PRIME.is(m + 6) && Predicates.PRIME.is(m + 8), true);
  }
}
