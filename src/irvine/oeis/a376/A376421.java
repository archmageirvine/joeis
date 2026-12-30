package irvine.oeis.a376;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a373.A373736;

/**
 * A376421 Numbers m with largest nondivisor k &lt;= m such that rad(k) | m is not a prime power, where rad = A007947.
 * @author Gregory Morse
 */
public class A376421 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376421() {
    super(1, 1, new A373736(), k -> k.signum() > 0 && !Predicates.PRIME_POWER.is(k));
  }
}
