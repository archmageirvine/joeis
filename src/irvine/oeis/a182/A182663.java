package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.MappedSumCountSequence;

/**
 * A182663 Number of ordered ways to write n = p + q with q &gt; 0 such that p and 2*p + prime(q) are both prime.
 * @author Gregory Morse
 */
public class A182663 extends MappedSumCountSequence {

  /** Construct the sequence. */
  public A182663() {
    super(1, p -> Predicates.PRIME.is(p) ? 2 * p : -1,
      q -> Functions.PRIME.l(q),
      s -> Predicates.PRIME.is(s));
  }
}
