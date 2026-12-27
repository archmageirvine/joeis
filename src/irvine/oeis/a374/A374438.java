package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A374438 Triangle read by rows: T(n, k) = T(n - 1, k) + T(n - 2, k - 2), with initial values T(n, k) = k + 1 for k &lt; 3.
 * @author Gregory Morse
 */
public class A374438 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return k < 3 ? Z.valueOf(k + 1) : get(n - 1, k).add(get(n - 2, k - 2));
  }

  /** Construct the sequence. */
  public A374438() {
    super(0);
  }
}
