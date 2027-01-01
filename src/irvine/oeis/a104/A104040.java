package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A104040 Triangular matrix T, read by rows, such that row n equals the absolute values of column (n+1) in the matrix inverse T^-1 (with extrapolated zeros): T(n,k) = -Sum_{j=1..[n+1/2]} (-1)^j*T(n-j+1,n-2*j+1)*T(n-j,k) with T(n,n)=1 (n&gt;=0) and T(n,n-1)=n (n&gt;=1).
 * @author Gregory Morse
 */
public class A104040 extends Triangle {

  /** Construct the sequence. */
  public A104040() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    if (n == k + 1) {
      return Z.valueOf(n);
    }
    return get(n - 1, k).multiply2().add(k < 2 ? Z.ZERO : get(n - 2, k - 2));
  }
}
