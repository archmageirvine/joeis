package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A235728 a(n) = |{0 &lt; k &lt; n - 2: 2*m + 1, m*(m+1) - prime(m) and m*(m+1) + prime(m) are all prime with m = phi(k) + phi(n-k)/2}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A235728 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A235728() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n - 3, (a, b) -> a + b / 2,
      m -> Predicates.PRIME.is(2 * m + 1) && Predicates.PRIME.is(m * (m + 1) - Functions.PRIME.l(m)) && Predicates.PRIME.is(m * (m + 1) + Functions.PRIME.l(m)), true);
  }
}
