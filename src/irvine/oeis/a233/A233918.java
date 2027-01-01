package irvine.oeis.a233;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A233918 a(n) = |{0 &lt; k &lt;= n/2: (phi(k) + phi(n-k))/2 is prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A233918 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A233918() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n / 2, (a, b) -> ((a + b) & 1) == 0 ? (a + b) / 2 : -1,
      m -> Predicates.PRIME.is(m), true);
  }
}
