package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.MappedSumCountSequence;

/**
 * A236968 Number of ordered ways to write n = k + m with k &gt; 0 and m &gt; 0 such that 6*k - 1, 6*k + 1 and k + phi(m) are all prime, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236968 extends MappedSumCountSequence {

  /** Construct the sequence. */
  public A236968() {
    super(1, k -> Predicates.PRIME.is(6 * k - 1) && Predicates.PRIME.is(6 * k + 1) ? k : -1,
      m -> Functions.PHI.l(m),
      s -> Predicates.PRIME.is(s));
  }
}
