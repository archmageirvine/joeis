package irvine.oeis.a125;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.RectangularArray;

/**
 * A125781 Rectangular table of partial sums after deleting columns k = m*(m+1)/2 - 2 for m &gt;= 2.
 * @author Gregory Morse
 */
public class A125781 extends RectangularArray {

  private static final class Rows extends MemoryFunctionInt2<Z> {
    private int retainedColumn(final int k) {
      int c = k;
      int m = 2;
      for (long omitted = 1; omitted <= c; omitted += ++m) {
        c = Math.incrementExact(c);
      }
      return c;
    }

    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0 || k == 0) {
        return Z.ONE;
      }
      return get(n, k - 1).add(get(n - 1, retainedColumn(k)));
    }
  }

  /** Construct the sequence. */
  public A125781() {
    super(new Rows()::get);
  }
}
