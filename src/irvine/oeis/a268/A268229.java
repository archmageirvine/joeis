package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A268229 Rotate the Sierpinski triangle A047999 counterclockwise by 45 degrees to get a square array; a(n) = period of row n.
 * @author Gregory Morse
 */
public class A268229 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    Z res = Z.TEN.pow(++mN);
    for (int bit = 1; bit > 0 && bit <= mN; bit <<= 1) {
      if ((mN & bit) == 0) {
        res = res.multiply(Z.TEN.pow(bit).add(1));
      }
    }
    return res;
  }
}
