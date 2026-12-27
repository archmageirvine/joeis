package irvine.oeis.a332;

import irvine.math.predicate.Predicates;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A332905 Decimal expansion of Sum_{p prime, k&gt;=1} 1 / 2^(p^k).
 * @author Gregory Morse
 */
public class A332905 extends RapidRationalSum {

  /** Construct the sequence. */
  public A332905() {
    super(0, 2, -1, k -> Predicates.PRIME_POWER.is(k) ? new Q(Z.ONE, Z.ONE.shiftLeft(k)) : Q.ZERO);
  }
}
