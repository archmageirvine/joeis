package irvine.oeis.a093;

import irvine.math.polynomial.KnuthFaulhaber;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A093558 Triangle of numerators of coefficients of Faulhaber polynomials used for sums of even powers.
 * @author Gregory Morse
 */
public class A093558 extends BaseTriangle {

  private final KnuthFaulhaber mTable = new KnuthFaulhaber();

  /** Construct the sequence. */
  public A093558() {
    super(2, 2, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mTable.coefficient(n, k, true).num();
  }
}
