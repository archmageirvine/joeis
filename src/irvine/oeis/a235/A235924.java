package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A235924 a(n) = |{0 &lt; k &lt; n: p = phi(k) + phi(n-k)/3 + 1, q = prime(p) - p + 1 and r = prime(q) - q + 1 are all prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A235924 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A235924() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n - 1, (a, b) -> b % 3 == 0 ? a + b / 3 + 1 : -1,
      m -> {
        if (!Predicates.PRIME.is(m)) {
          return false;
        }
        final long q = Functions.PRIME.l(m) - m + 1;
        return Predicates.PRIME.is(q) && Predicates.PRIME.is(Functions.PRIME.l(q) - q + 1);
      }, true);
  }
}
