package irvine.oeis.a007;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A007649 Number of set-like molecular species of degree n.
 * @author Sean A. Irvine
 */
public class A007649 extends EulerTransform {

  /** Construct the sequence. */
  public A007649() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    // After Joerg Arndt: the exponent at n uses only proper divisors.
    if (mN == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      if (d.intValue() < mN) {
        sum = sum.add(mBs.get(d.intValue()));
      }
    }
    return sum;
  }
}
