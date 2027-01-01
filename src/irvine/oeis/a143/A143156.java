package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A143156 Triangle read by rows, T(n,k) = Sum_{j=k..n} A001511(j); = A000012 * (A001511 * 0^(n-k)) * A000012; 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A143156 extends Triangle {

  /** Construct the sequence. */
  public A143156() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // Sum of 1 + v_2(j) using Legendre's formula.
    return Z.valueOf(2L * (n - k + 1) - Integer.bitCount(n + 1) + Integer.bitCount(k));
  }
}
