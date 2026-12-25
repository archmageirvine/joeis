package irvine.oeis.a093;

import irvine.math.polynomial.KnuthFaulhaber;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A093559 Triangle of denominators of coefficients of Faulhaber polynomials used for sums of even powers.
 * @author Gregory Morse
 */
public class A093559 extends BaseTriangle {

  private final KnuthFaulhaber mTable = new KnuthFaulhaber();

  /** Construct the sequence. */
  public A093559() {
    super(2, 2, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mTable.coefficient(n, k, true).den();
  }
}
