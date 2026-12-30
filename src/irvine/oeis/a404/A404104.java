package irvine.oeis.a404;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A404104 a(n) = Product_{k=1..n} prime(2*k-1) + Product_{k=1..n} prime(2*k).
 * @author Gregory Morse
 */
public class A404104 extends A000040 {

  private Z mOdd = Z.ONE;
  private Z mEven = Z.ONE;

  @Override
  public Z next() {
    mOdd = mOdd.multiply(super.next());
    mEven = mEven.multiply(super.next());
    return mOdd.add(mEven);
  }
}
