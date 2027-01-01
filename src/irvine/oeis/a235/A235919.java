package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A235919 a(n) = |{0 &lt; k &lt; n - 2: p = prime(k) + phi(n-k)/2, prime(p) - p + 1 and (p^2 - 1)/4 - prime(p) are all prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A235919 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A235919() {
    super(Functions.PRIME::l, Functions.PHI::l, n -> n - 3, (a, b) -> a + b / 2,
      m -> Predicates.PRIME.is(m) && Predicates.PRIME.is(Functions.PRIME.l(m) - m + 1) && Predicates.PRIME.is((Math.multiplyExact(m, m) - 1) / 4 - Functions.PRIME.l(m)), true);
  }
}
