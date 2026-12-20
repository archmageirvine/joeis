package irvine.oeis.a001;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A001875 Convolved Fibonacci numbers.
 * @author Sean A. Irvine
 */
public class A001875 extends GeneratingFunctionSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  /** Construct the sequence. */
  public A001875() {
    super(RING.one(), RING.pow(Polynomial.create(1, -1, -1), 7));
  }
}
