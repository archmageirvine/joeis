package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A134577 Triangle read by rows: T(n,k) = tau(n/k)*k if k divides n, T(n,k) = 0 otherwise, where tau = A000005.
 * @author Gregory Morse
 */
public class A134577 extends BaseTriangle {

  /** Construct the sequence. */
  public A134577() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return n % k == 0 ? Functions.SIGMA0.z(n / k).multiply(k) : Z.ZERO;
  }
}
