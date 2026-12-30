package irvine.oeis.a242;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A242498 Number T(n,k) of compositions of n, where k is the difference between the number of odd parts and the number of even parts; triangle T(n,k), n&gt;=0, -floor(n/2)+(n mod 2)&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A242498 extends BaseTriangle {

  /** Construct the sequence. */
  public A242498() {
    super(0, 0, 0, n -> n + n / 2 - (n & 1) + 1);
  }

  private Z term(final int n, final int k) {
    final int col = k + n / 2 - (n & 1);
    return n < 0 || col < 0 || k > n ? Z.ZERO : mRows.get(n)[col];
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // Append 1, append 2, or increase the last part by 2.
    final int d = k - n / 2 + (n & 1);
    final Z sum = term(n - 1, d - 1).add(term(n - 2, d + 1));
    return n > 2 ? sum.add(term(n - 2, d)) : sum;
  }
}
