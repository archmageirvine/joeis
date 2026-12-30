package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.MappedSumCountSequence;

/**
 * A182662 Number of ordered ways to write n = p + q with q &gt; 0 such that p, 3*(p + prime(q)) - 1 and 3*(p + prime(q)) + 1 are all prime.
 * @author Gregory Morse
 */
public class A182662 extends MappedSumCountSequence {

  /** Construct the sequence. */
  public A182662() {
    super(1, p -> Predicates.PRIME.is(p) ? p : -1,
      q -> Functions.PRIME.l(q),
      s -> Predicates.PRIME.is(3 * s - 1) && Predicates.PRIME.is(3 * s + 1));
  }
}
