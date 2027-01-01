package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A234246 a(n) = |{0 &lt; k &lt; n: k*phi(n-k) + 1 is a square}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A234246 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A234246() {
    super(k -> k, Functions.PHI::l, n -> n - 1, (a, b) -> a * b + 1,
      m -> Predicates.SQUARE.is(m), false);
  }
}
