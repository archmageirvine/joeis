package irvine.oeis.a232;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.MappedSumCountSequence;

/**
 * A232353 Number of ways to write n = k + m with k &gt; 0 and m &gt; 0 such that p = prime(k) + phi(m) and p*(p+1) - prime(p) are both prime, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A232353 extends MappedSumCountSequence {

  /** Construct the sequence. */
  public A232353() {
    super(1, k -> Functions.PRIME.l(k), m -> Functions.PHI.l(m),
      p -> Predicates.PRIME.is(p) && Predicates.PRIME.is(Math.multiplyExact(p, p + 1) - Functions.PRIME.l(p)));
  }
}
