package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A235805 a(n) = |{0 &lt; k &lt; n - 2: 2*m + 1, m*(m+1) - prime(m) and m*(m+1) - prime(m+1) are all prime with m = phi(k) + phi(n-k)/2}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A235805 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A235805() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n - 3, (a, b) -> a + b / 2,
      m -> Predicates.PRIME.is(2 * m + 1) && Predicates.PRIME.is(m * (m + 1) - Functions.PRIME.l(m)) && Predicates.PRIME.is(m * (m + 1) - Functions.PRIME.l(m + 1)), true);
  }
}
