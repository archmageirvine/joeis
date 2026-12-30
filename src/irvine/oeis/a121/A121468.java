package irvine.oeis.a121;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A121468 Triangle read by rows: T(n,k) is the number of k-cell columns in all directed column-convex polyominoes of area n (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A121468 extends LambdaTable {

  /** Construct the sequence. */
  public A121468() {
    super(1, 1, n -> new Integer[] {1, n}, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n == k) {
          return Z.ONE;
        }
        Z sum = Functions.FIBONACCI.z(2L * (n - k) - 1).multiply(k);
        for (int j = 1; j <= n - k; ++j) {
          sum = sum.add(get(n - j, k).multiply(j));
        }
        return sum;
      }
    }::get);
  }
}
