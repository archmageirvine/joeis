package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A235987 a(n) = |{0 &lt; k &lt; n: p = prime(k) + phi(n-k) is a Sophie prime having 2 as a primitive root}|.
 * @author Gregory Morse
 */
public class A235987 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A235987() {
    super(Functions.PRIME::l, Functions.PHI::l, n -> n - 1, Math::addExact,
      p -> Predicates.SOPHIE_GERMAIN.is(p) && Functions.ORDER.l(p, 2) == p - 1, true);
  }
}
