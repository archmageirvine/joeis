package irvine.oeis.a378;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A378716 Triangle read by rows: T(n,k) is the number of k-Fibonacci polyominoes with an area of n, with k &gt; 1.
 * @author Gregory Morse
 */
public class A378716 extends LambdaTriangle {

  /** Construct the sequence. */
  public A378716() {
    super(3, 2, 2, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n == 0) {
          return Z.ONE;
        }
        Z sum = Z.ZERO;
        for (int j = 1; j <= k && A378704.area(k, j) <= n; ++j) {
          sum = sum.add(get(n - A378704.area(k, j), k));
        }
        return sum;
      }
    }::get);
  }
}
