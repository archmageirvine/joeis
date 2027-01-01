package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A236552 a(n) = |{0 &lt; k &lt; n: 6*k - 1, 6*k + 1, 6*k + 5 and prime(n-k) + 6 are all prime}|.
 * @author Gregory Morse
 */
public class A236552 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A236552() {
    super(k -> Predicates.PRIME.is(6L * k - 1) && Predicates.PRIME.is(6L * k + 1) && Predicates.PRIME.is(6L * k + 5) ? 1 : 0,
      k -> Predicates.PRIME.is(Functions.PRIME.l(k) + 6) ? 1 : 0,
      n -> n - 1, (a, b) -> a * b, m -> m == 1, false);
  }
}
