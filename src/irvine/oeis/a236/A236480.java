package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A236480 a(n) = |{0 &lt; k &lt; n-2: p = 2*phi(k) + phi(n-k)/2 + 1, prime(p) + 2 and prime(prime(p)) + 2 are all prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236480 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A236480() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n - 3, (a, b) -> 2 * a + b / 2 + 1,
      m -> Predicates.PRIME.is(m) && Predicates.PRIME.is(Functions.PRIME.l(m) + 2) && Predicates.PRIME.is(Functions.PRIME.l(Functions.PRIME.l(m)) + 2), true);
  }
}
