package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A321960 Array of sequences read by descending antidiagonals, A(n) the Jacobi square of the sequence n, n+1, n+2, ....
 * @author Gregory Morse
 */
public class A321960 extends MemoryFunctionInt2Sequence<Z> {

  private final boolean mJacobi;
  private int mN = -1;
  private int mK = 0;

  /**
   * Construct the array.
   * @param jacobi true for the Jacobi square, false for the Stieltjes fraction
   */
  protected A321960(final boolean jacobi) {
    super(0);
    mJacobi = jacobi;
  }

  /** Construct the sequence. */
  public A321960() {
    this(true);
  }

  @Override
  protected Z compute(final int m, final int n) {
    // F_m = 1 + m * (x F_m + x^2 F_m F_{m+1}) in the Jacobi case,
    // F_m = 1 + m * x F_m F_{m+1} in the Stieltjes case.
    if (n == 0) {
      return Z.ONE;
    }
    if (m == 0) {
      return Z.ZERO;
    }
    Z sum = mJacobi ? get(m, n - 1) : Z.ZERO;
    final int d = n - (mJacobi ? 2 : 1);
    for (int j = 0; j <= d; ++j) {
      sum = sum.add(get(m, j).multiply(get(m + 1, d - j)));
    }
    return sum.multiply(m);
  }

  /**
   * Return an entry on an antidiagonal.
   * @param n antidiagonal index
   * @param k position on the antidiagonal
   * @return the entry
   */
  protected Z entry(final int n, final int k) {
    return get(k, n - k);
  }

  @Override
  public Z next() {
    if (mK > mN) {
      ++mN;
      mK = 0;
    }
    return entry(mN, mK++);
  }
}
