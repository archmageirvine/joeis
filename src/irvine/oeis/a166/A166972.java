package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A166972 Triangle T(n,k) read by rows: T(n,k) = (n-k+1)*T(n-1,k-1) + (3*k-2)*k*T(n-1,k), initialized by T(n,1) = T(n,n) = 1.
 * @author Gregory Morse
 */
public class A166972 extends Triangle {

  /** Construct the sequence. */
  public A166972() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.ONE : get(n - 1, k - 1).multiply(n - k + 1).add(get(n - 1, k).multiply(3L * k + 1).multiply(k + 1));
  }
}
