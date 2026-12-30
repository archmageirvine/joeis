package irvine.oeis.a121;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A121300 Triangle read by rows: T(n,k) is the number of directed column-convex polyominoes of area n and having k cells in the longest column (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A121300 extends LambdaTable {

  protected A121300(final boolean longest) {
    super(1, 1, n -> new Integer[] {1, n}, null);
    // Bound every column above (below) by k. A first column of
    // length j offers j attachment sites for the rest of the pile.
    final MemoryFunctionInt2<Z> bounded = new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        final int lo = longest ? 1 : k;
        final int hi = longest ? Math.min(n, k) : n;
        Z sum = lo <= n && n <= hi ? Z.ONE : Z.ZERO;
        for (int j = lo; j <= hi && j < n; ++j) {
          sum = sum.add(get(n - j, k).multiply(j));
        }
        return sum;
      }
    };
    mLambda = (n, k) -> bounded.get(n, k).subtract(bounded.get(n, longest ? k - 1 : k + 1));
  }

  /** Construct the sequence. */
  public A121300() {
    this(true);
  }
}
