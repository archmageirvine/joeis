package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a236.A236961;

/**
 * A359716 Central terms of triangle A236961: a(n) = A236961(2*n,n) for n &gt;= 0.
 * @author Gregory Morse
 */
public class A359716 extends Sequence0 {

  private final A236961 mTriangle = new A236961();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mTriangle.get(2 * mN, mN);
  }
}
