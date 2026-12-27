package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.a328.A328773;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A330693 Regular subtriangle of A328773: T(n,k) is the number of the balanced colored digraphs on n nodes with k colors, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A330693 extends BaseTriangle {

  /** Construct the sequence. */
  public A330693() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final int[] sizes = new int[k];
    for (int j = 0; j < k; ++j) {
      sizes[j] = n / k + (j < n % k ? 1 : 0);
    }
    return A328773.count(sizes);
  }
}
