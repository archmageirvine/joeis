package irvine.oeis.a275;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a001.A001187;
import irvine.oeis.triangle.Triangle;

/**
 * A275595 Triangular array read by rows: T(n,k) is the number of simple labeled graphs on n vertices, n&gt;=1, with exactly k connected components, 1&lt;=k&lt;=n, such that the vertices labeled with 1,2,...,k are all in different components.
 * @author Gregory Morse
 */
public class A275595 extends Triangle {

  private final A001187 mConnected = new A001187();

  /** Construct the sequence. */
  public A275595() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return mConnected.a(n + 1);
    }
    // Choose the unmarked vertices joining the first marked vertex.
    Z sum = Z.ZERO;
    for (int j = 0; j <= n - k; ++j) {
      sum = sum.add(Binomial.binomial(n - k, j).multiply(mConnected.a(j + 1)).multiply(get(n - j - 1, k - 1)));
    }
    return sum;
  }
}
