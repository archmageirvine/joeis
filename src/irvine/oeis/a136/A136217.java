package irvine.oeis.a136;

import java.util.function.LongUnaryOperator;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A136217 Square array, read by antidiagonals, where row n+1 is generated from row n by first removing terms in row n at positions {floor(m*(m+7)/6), m&gt;=0} and then taking partial sums, starting with all 1's in row 0.
 * @author Gregory Morse
 */
public class A136217 extends AntidiagonalSequence {

  static long position(final long m) {
    return m * (m + 7) / 6;
  }

  protected A136217(final LongUnaryOperator position) {
    super(new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int k, final int n) {
        if (n == 0) {
          return Z.ONE;
        }
        Z sum = Z.ZERO;
        int m = 0;
        for (int j = 0; j - m <= k; ++j) {
          if (j == position.applyAsLong(m)) {
            ++m;
          } else {
            sum = sum.add(get(j, n - 1));
          }
        }
        return sum;
      }
    });
  }

  /** Construct the sequence. */
  public A136217() {
    this(A136217::position);
  }
}
