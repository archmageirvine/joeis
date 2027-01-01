package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A236138 a(n) = |{0 &lt; k &lt; n: p = phi(k) + phi(n-k)/3 - 1, prime(p-1) - (p-1) and prime(p-1) - 2*prime((p-1)/2) are all prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236138 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A236138() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n - 1, (a, b) -> b % 3 == 0 ? a + b / 3 - 1 : -1,
      m -> m > 2 && Predicates.PRIME.is(m) && Predicates.PRIME.is(Functions.PRIME.l(m - 1) - (m - 1)) && Predicates.PRIME.is(Functions.PRIME.l(m - 1) - 2 * Functions.PRIME.l((m - 1) / 2)), true);
  }
}
