package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A236097 a(n) = |{0 &lt; k &lt; n-2: p = phi(k) + phi(n-k)/2 + 1, prime(p) - p - 1 and prime(p) - p + 1 are all prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236097 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A236097() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n - 3, (a, b) -> a + b / 2 + 1,
      m -> Predicates.PRIME.is(m) && Predicates.PRIME.is(Functions.PRIME.l(m) - m - 1) && Predicates.PRIME.is(Functions.PRIME.l(m) - m + 1), true);
  }
}
