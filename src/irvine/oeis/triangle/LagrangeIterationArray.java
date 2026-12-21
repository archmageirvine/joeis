package irvine.oeis.triangle;

import java.util.function.IntFunction;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Iterate the substitution x -&gt; x G^p with multiplier G^r, where
 * G = 1 + x G^d or G = exp(x G^d).
 * @author Gregory Morse
 */
public class LagrangeIterationArray extends UpperLeftTriangle {

  private final MemoryFunctionInt2<Z> mTable;

  protected LagrangeIterationArray(final int offset, final int d, final int p, final int r, final boolean exponential, final IntFunction<Z> initial) {
    super(offset, offset, 0, -1);
    mTable = new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (k == 0) {
          return initial.apply(n);
        }
        Z sum = get(n, k - 1);
        for (int j = offset; j < n; ++j) {
          // Lagrange inversion for [x^m] G^s, with factorial scaling in the exponential case.
          final int m = n - j;
          final long s = (long) p * j + r;
          final long t = s + (long) d * m;
          final Z coeff = exponential
            ? Binomial.binomial(n, j).multiply(s).multiply(Z.valueOf(t).pow(m - 1))
            : Binomial.binomial(t, m).multiply(s).divide(t);
          sum = sum.add(get(j, k - 1).multiply(coeff));
        }
        return sum;
      }
    };
  }

  protected LagrangeIterationArray(final int d, final int p, final int r, final boolean exponential) {
    this(0, d, p, r, exponential, n -> n == 0 ? Z.ONE : Z.ZERO);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mTable.get(n, k);
  }
}
