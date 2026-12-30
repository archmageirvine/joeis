package irvine.oeis.a336;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A336422 Number of ways to choose a divisor of a divisor of n, both having distinct prime exponents.
 * @author Gregory Morse
 */
public class A336422 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A336422() {
    super(1, 1, false, (n, x, y) -> y.mod(x).isZero() && Predicates.DISTINCT_EXPONENTS.is(x) && Predicates.DISTINCT_EXPONENTS.is(y) ? Z.ONE : Z.ZERO);
  }
}
