package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A236192 a(n) = |{0 &lt; k &lt; n: p = phi(k) + phi(n-k)/4 + 1, prime(p)^2 + (2*p)^2 and p^2 + (2*prime(p))^2 are all prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236192 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A236192() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n - 1, (a, b) -> b % 4 == 0 ? a + b / 4 + 1 : -1,
      m -> {
        if (!Predicates.PRIME.is(m)) {
          return false;
        }
        final long p = Functions.PRIME.l(m);
        final long r = Math.multiplyExact(p, p);
        final long s = m * m;
        return Predicates.PRIME.is(Math.addExact(r, 4 * s)) && Predicates.PRIME.is(Math.addExact(s, Math.multiplyExact(4, r)));
      }, true);
  }
}
