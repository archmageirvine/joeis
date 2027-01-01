package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A236074 a(n) = |{0 &lt; k &lt; n: p = phi(k) + phi(n-k)/6 + 1, prime(2*p) - 2*prime(p) and prime(p) - 2*prime((p-1)/2) are all prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236074 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A236074() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n - 1, (a, b) -> b % 6 == 0 ? a + b / 6 + 1 : -1,
      m -> m > 2 && Predicates.PRIME.is(m) && Predicates.PRIME.is(Functions.PRIME.l(2 * m) - 2 * Functions.PRIME.l(m)) && Predicates.PRIME.is(Functions.PRIME.l(m) - 2 * Functions.PRIME.l((m - 1) / 2)), true);
  }
}
