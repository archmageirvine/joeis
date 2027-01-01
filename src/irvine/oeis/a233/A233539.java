package irvine.oeis.a233;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A233539 a(n) = |{0 &lt; k &lt; n-2: m - 1, m + 1, prime(m) - m and prime(m) + m are all prime with m = phi(k) + phi(n-k)/2}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A233539 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A233539() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n - 3, (a, b) -> a + b / 2,
      m -> Predicates.PRIME.is(m - 1) && Predicates.PRIME.is(m + 1) && Predicates.PRIME.is(Functions.PRIME.l(m) - m) && Predicates.PRIME.is(Functions.PRIME.l(m) + m), true);
  }
}
