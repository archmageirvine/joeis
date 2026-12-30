package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.MappedSumCountSequence;

/**
 * A236460 Number of ordered ways to write n = k + m with k &gt; 0 and m &gt; 0 such that p = phi(k) + phi(m)/2 - 1, prime(p) + 4 and prime(p) + 6 are all prime, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236460 extends MappedSumCountSequence {

  /** Construct the sequence. */
  public A236460() {
    super(1, k -> Functions.PHI.l(k) - 1,
      m -> m > 2 ? Functions.PHI.l(m) / 2 : -1,
      p -> Predicates.PRIME.is(p) && Predicates.PRIME.is(Functions.PRIME.l(p) + 4) && Predicates.PRIME.is(Functions.PRIME.l(p) + 6));
  }
}
