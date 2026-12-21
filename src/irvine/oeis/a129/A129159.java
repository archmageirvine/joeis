package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002212;
import irvine.oeis.a108.A108198;
import irvine.oeis.triangle.LambdaTable;

/**
 * A129159 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having abscissa of the first return to the x-axis equal to 2k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A129159 extends LambdaTable {

  private final A108198 mEnd = new A108198();
  private final DirectSequence mPaths = DirectSequence.create(new A002212());

  /** Construct the sequence. */
  public A129159() {
    super(1, 1, n -> new Integer[] {1, n}, null);
    mLambda = this::count;
  }

  private Z end(final int n, final int k) {
    return n == 0 && k == 0 ? Z.ONE : k <= 0 || k > n ? Z.ZERO : mEnd.compute(n - 1, k - 1);
  }

  private Z count(final int n, final int k) {
    // First return by L (necessarily final), or by D with an arbitrary suffix.
    Z sum = end(n - 1, k);
    for (int j = 0; j < n; ++j) {
      sum = sum.add(end(j, k - 1).multiply(mPaths.a(n - 1 - j)));
    }
    return sum;
  }
}
