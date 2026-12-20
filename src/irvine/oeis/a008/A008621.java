package irvine.oeis.a008;

import irvine.math.group.PolynomialRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A008621 Expansion of 1/((1-x)*(1-x^4)).
 * @author Sean A. Irvine
 */
public class A008621 extends GeneratingFunctionSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  /** Construct the sequence. */
  public A008621() {
    super(RING.one(), RING.multiply(RING.oneMinusXToTheN(1), RING.oneMinusXToTheN(4)));
  }
}
