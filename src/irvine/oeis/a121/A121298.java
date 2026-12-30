package irvine.oeis.a121;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A121298 Triangle read by rows: T(n,k) is the number of directed column-convex polyominoes of area n and height k (1&lt;=k&lt;=n; here by the height of a polyomino one means the number of lines of slope -1 that pass through the centers of the polyomino cells).
 * @author Gregory Morse
 */
public class A121298 extends LambdaTable {

  /** Construct the sequence. */
  public A121298() {
    super(1, 1, n -> new Integer[] {1, n}, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (k < 1 || n < k) {
          return Z.ZERO;
        }
        if (n == 1) {
          return Z.ONE;
        }
        Z sum = get(n - 1, k - 1);
        for (int j = 1; j < k; ++j) {
          sum = sum.add(get(n - k, j)).add(get(n - j, k - 1));
        }
        return sum;
      }
    }::get);
  }
}
