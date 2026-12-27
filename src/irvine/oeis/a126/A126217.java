package irvine.oeis.a126;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A126217 Triangle read by rows: T(n,k) is the number of 321-avoiding permutations of {1,2,...,n} having longest increasing subsequence of length k (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A126217 extends BaseTriangle {

  /** Construct the sequence. */
  public A126217() {
    super(0, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return 2 * k < n ? Z.ZERO : Binomial.binomial(n, k).subtract(Binomial.binomial(n, k + 1)).square();
  }
}
