package irvine.oeis.a093;

import irvine.math.polynomial.KnuthFaulhaber;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A093557 Triangle of denominators of coefficients of Faulhaber polynomials in Knuth's version.
 * @author Gregory Morse
 */
public class A093557 extends BaseTriangle {

  private final KnuthFaulhaber mTable = new KnuthFaulhaber();

  /** Construct the sequence. */
  public A093557() {
    super(1, 1, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mTable.coefficient(n, k, false).den();
  }
}
