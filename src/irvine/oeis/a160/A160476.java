package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A160476 The first right hand column of the Zeta and Lambda triangles.
 * @author Gregory Morse
 */
public class A160476 extends Sequence2 {

  private final A160479 mZL = new A160479();
  private Z mProduct = null;

  @Override
  public Z next() {
    mProduct = mProduct == null ? Z.ONE : mProduct.multiply(mZL.next());
    return mProduct;
  }
}
