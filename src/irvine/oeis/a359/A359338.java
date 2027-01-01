package irvine.oeis.a359;

import irvine.math.z.Z;

/**
 * A359338 Minimum exponent of the powers of x corresponding to the maximum coefficient of the product x^2*(x^2 + x^3)*(x^2 + x^3 + x^5)*...*(x^2 + x^3 + x^5 + ... + x^prime(n)).
 * @author Gregory Morse
 */
public class A359338 extends A359328 {

  @Override
  public Z next() {
    final Z max = super.next();
    return Z.valueOf(mProduct.indexOf(max));
  }
}
