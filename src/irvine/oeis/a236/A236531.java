package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A236531 a(n) = |{0 &lt; k &lt; n: {6*k -1 , 6*k + 1} and {prime(n-k), prime(n-k) + 2} are both twin prime pairs}|.
 * @author Gregory Morse
 */
public class A236531 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A236531() {
    super(k -> Predicates.PRIME.is(6L * k - 1) && Predicates.PRIME.is(6L * k + 1) ? 1 : 0,
      k -> Predicates.PRIME.is(Functions.PRIME.l(k) + 2) ? 1 : 0,
      n -> n - 1, (a, b) -> a * b, m -> m == 1, false);
  }
}
