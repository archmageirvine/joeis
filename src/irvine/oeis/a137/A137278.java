package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.a136.A136018;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A137278 Triangle read by rows: g(n,k) = number of ideals of size k in a garland (or double fence) of order n.
 * @author Gregory Morse
 */
public class A137278 extends BaseTriangle {

  private final A136018 mT = new A136018();

  /** Construct the sequence. */
  public A137278() {
    super(0, 0, 0, n -> 2 * n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 0) {
      for (int j = 0; j <= n; ++j) {
        mT.next();
      }
    }
    return mT.get(n, Math.abs(n - k));
  }
}
