package irvine.oeis.a233;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A233547 a(n) = |{0 &lt; k &lt; n/2: phi(k)*phi(n-k) - 1 and phi(k)*phi(n-k) + 1 are both prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A233547 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A233547() {
    super(Functions.PHI::l, Functions.PHI::l, n -> (n - 1) / 2, (a, b) -> a * b,
      m -> Predicates.PRIME.is(m - 1) && Predicates.PRIME.is(m + 1), false);
  }
}
