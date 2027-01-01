package irvine.oeis.a327;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A327501 Maximum divisor of n that is 1 or not a perfect power.
 * @author Gregory Morse
 */
public class A327501 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A327501() {
    super(1, Z.ONE, Z::max, (n, d) -> Predicates.POWER.is(d) ? Z.ONE : d);
  }
}
