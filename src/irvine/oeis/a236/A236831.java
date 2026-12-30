package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.MappedSumCountSequence;

/**
 * A236831 Number of ordered ways to write n = p + q with q &gt; 0 such that p, p + 2 and p + prime(q) + 1 are all prime.
 * @author Gregory Morse
 */
public class A236831 extends MappedSumCountSequence {

  /** Construct the sequence. */
  public A236831() {
    super(1, p -> Predicates.PRIME.is(p) && Predicates.PRIME.is(p + 2) ? p : -1,
      q -> Functions.PRIME.l(q),
      s -> Predicates.PRIME.is(s + 1));
  }
}
