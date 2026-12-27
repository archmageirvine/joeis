package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A245667 Number T(n,k) of sequences in {1,...,n}^n with longest increasing subsequence of length k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A245667 extends BaseTriangle {

  /** Construct the sequence. */
  public A245667() {
    super(0, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    // RSK and the hook-content formula, with the strict subsequence measured by column length.
    final IntegerPartition part = new IntegerPartition(n);
    Z sum = Z.ZERO;
    int[] p;
    while ((p = part.next()) != null) {
      if (p.length == k) {
        Z t = IntegerPartition.numStandardYoungTableaux(p).square();
        for (int i = 0; i < k; ++i) {
          for (int j = 0; j < p[i]; ++j) {
            t = t.multiply(n + j - i);
          }
        }
        sum = sum.add(t);
      }
    }
    return sum.divide(Functions.FACTORIAL.z(n));
  }
}
