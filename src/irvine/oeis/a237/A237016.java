package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A237016 a(n) = |{0 &lt; k &lt; n: phi(k)*sigma(n-k) is a square}|, where phi(.) is Euler's totient function and sigma(j) is the sum of all positive divisors of j.
 * @author Gregory Morse
 */
public class A237016 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A237016() {
    super(Functions.PHI::l, Functions.SIGMA1::l, n -> n - 1, (a, b) -> Math.multiplyExact(a, b),
      m -> Predicates.SQUARE.is(m), false);
  }
}
