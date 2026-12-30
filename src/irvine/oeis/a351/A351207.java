package irvine.oeis.a351;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A351207 Number of ordered pairs of divisors of n whose sum is squarefree.
 * @author Gregory Morse
 */
public class A351207 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A351207() {
    super(1, 1, false, (n, x, y) -> Predicates.SQUARE_FREE.is(x.add(y)) ? (x.equals(y) ? Z.ONE : Z.TWO) : Z.ZERO);
  }
}
