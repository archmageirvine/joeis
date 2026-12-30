package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.MappedSumCountSequence;

/**
 * A236573 Number of ordered ways to write n = k + m (k &gt; 0, m &gt; 0) such that p = 2*k + phi(m) - 1, prime(p + 2) + 2 and 2*n - p are all prime, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236573 extends MappedSumCountSequence {

  /** Construct the sequence. */
  public A236573() {
    super(1, k -> 2 * k - 1,
      m -> {
        final long phi = Functions.PHI.l(m);
        return Predicates.PRIME.is(2 * m - phi + 1) ? phi : -1;
      },
      p -> Predicates.PRIME.is(p) && Predicates.PRIME.is(Functions.PRIME.l(p + 2) + 2));
  }
}
