package irvine.oeis.a233;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A233439 a(n) = |{0 &lt; k &lt; n: prime(k)^2 + 4*prime(n-k)^2 is prime}|.
 * @author Gregory Morse
 */
public class A233439 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A233439() {
    super(Functions.PRIME::l, Functions.PRIME::l, n -> n - 1, (a, b) -> Math.addExact(Math.multiplyExact(a, a), Math.multiplyExact(4 * b, b)),
      m -> Predicates.PRIME.is(m), false);
  }
}
