package irvine.oeis.a233;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A233529 a(n) = |{0 &lt; k &lt;= n/2: prime(k)*prime(n-k) - 6 is prime}|.
 * @author Gregory Morse
 */
public class A233529 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A233529() {
    super(Functions.PRIME::l, Functions.PRIME::l, n -> n / 2, (a, b) -> Math.multiplyExact(a, b) - 6,
      m -> Predicates.PRIME.is(m), false);
  }
}
