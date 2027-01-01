package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A235917 a(n) = |{0 &lt; k &lt; n - 2: p = prime(k) + phi(n-k)/2, p^2 - 1 - prime(p) and (p^2 - 1)/2 - prime(p) are all prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A235917 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A235917() {
    super(Functions.PRIME::l, Functions.PHI::l, n -> n - 3, (a, b) -> a + b / 2,
      m -> Predicates.PRIME.is(m) && Predicates.PRIME.is(Math.multiplyExact(m, m) - 1 - Functions.PRIME.l(m)) && Predicates.PRIME.is((m * m - 1) / 2 - Functions.PRIME.l(m)), true);
  }
}
