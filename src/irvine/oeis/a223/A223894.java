package irvine.oeis.a223;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a001.A001187;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A223894 Triangular array read by rows: T(n,k) is the number of connected components with size k summed over all simple labeled graphs on n nodes; n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A223894 extends BaseTriangle {

  private final A001187 mConnected = new A001187();

  /** Construct the sequence. */
  public A223894() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return Binomial.binomial(n, k).multiply(mConnected.a(k)).shiftLeft((long) (n - k) * (n - k - 1) / 2);
  }
}
