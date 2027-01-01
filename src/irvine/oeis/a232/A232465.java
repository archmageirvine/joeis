package irvine.oeis.a232;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A232465 a(n) = |{0 &lt; k &lt;= n/2: prime(k) + prime(n-k) - 1 is prime}|.
 * @author Gregory Morse
 */
public class A232465 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A232465() {
    super(Functions.PRIME::l, Functions.PRIME::l, n -> n / 2, (a, b) -> a + b - 1,
      m -> Predicates.PRIME.is(m), true);
  }
}
