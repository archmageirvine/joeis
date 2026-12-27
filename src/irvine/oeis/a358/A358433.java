package irvine.oeis.a358;

import irvine.math.group.NilpotentMatrixCounts;
import irvine.math.z.Z;
import irvine.oeis.a002.A002884;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A358433 Triangular array read by rows.  T(n,k) is the number of n X n matrices over GF(2) with index k, n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A358433 extends LambdaTriangle {

  /** Construct the sequence. */
  public A358433() {
    this(new A002884(), new NilpotentMatrixCounts(2));
  }

  private A358433(final A002884 orders, final NilpotentMatrixCounts nilpotent) {
    super(1, 1, 1, (n, k) -> {
      final Z order = orders.a(n);
      Z sum = k == 1 ? order : Z.ZERO;
      for (int d = k; d <= n; ++d) {
        sum = sum.add(order.divide(orders.a(d)).multiply(nilpotent.index(d, k)));
      }
      return sum;
    });
  }
}
