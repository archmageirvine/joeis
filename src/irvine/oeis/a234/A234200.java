package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A234200 a(n) = |{0 &lt; k &lt; n/2: k*phi(n-k) - 1 and k*phi(n-k) + 1 are both prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A234200 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A234200() {
    super(k -> k, Functions.PHI::l, n -> (n - 1) / 2, (a, b) -> a * b,
      m -> Predicates.PRIME.is(m - 1) && Predicates.PRIME.is(m + 1), false);
  }
}
