package irvine.oeis.a001;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A001849 Crystal ball sequence for 7-dimensional cubic lattice.
 * @author Sean A. Irvine
 */
public class A001849 extends GeneratingFunctionSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  /** Construct the sequence. */
  public A001849() {
    super(RING.pow(Polynomial.create(1, 1), 7), RING.pow(Polynomial.create(1, -1), 8));
  }
}
