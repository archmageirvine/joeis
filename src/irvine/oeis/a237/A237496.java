package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.MappedSumCountSequence;

/**
 * A237496 Number of ordered ways to write n = k + m (0 &lt; k &lt;= m) with pi(k) + pi(m) - 2 prime, where pi(.) is given by A000720.
 * @author Gregory Morse
 */
public class A237496 extends MappedSumCountSequence {

  /** Construct the sequence. */
  public A237496() {
    super(1, k -> Functions.PRIME_PI.l(k),
      s -> Predicates.PRIME.is(s - 2));
  }
}
