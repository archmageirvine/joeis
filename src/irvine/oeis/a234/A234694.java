package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A234694 a(n) = |{0 &lt; k &lt; n: p = k + prime(n-k) and prime(p) - p + 1 are both prime}|.
 * @author Gregory Morse
 */
public class A234694 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A234694() {
    super(k -> k, Functions.PRIME::l, n -> n - 1, (a, b) -> a + b,
      m -> Predicates.PRIME.is(m) && Predicates.PRIME.is(Functions.PRIME.l(m) - m + 1), true);
  }
}
