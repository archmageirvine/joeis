package irvine.oeis;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Coefficients of successive iterates of a polynomial with zero constant term.
 * @author Gregory Morse
 */
public class PolynomialIterationSequence extends Sequence0 {
  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Polynomial<Z> mFunction;
  private Polynomial<Z> mIterate = RING.x();
  private int mPosition = 0;

  /**
   * Construct a sequence of rows starting with the identity polynomial.
   * @param function coefficients of the polynomial in ascending degree
   */
  public PolynomialIterationSequence(final long... function) {
    mFunction = Polynomial.create(function);
  }

  @Override
  public Z next() {
    if (++mPosition > mIterate.degree()) {
      mIterate = RING.substitute(mFunction, mIterate, Math.multiplyExact(mFunction.degree(), mIterate.degree()));
      mPosition = 1;
    }
    return mIterate.coeff(mPosition);
  }
}
