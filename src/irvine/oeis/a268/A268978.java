package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A268978 Triangle T(n,k) read by rows with 1 &lt;= k &lt;= n: number of entries in the first n rows of Pascal's triangle that are divisible by k.
 * @author Gregory Morse
 */
public class A268978 extends Triangle {

  private final Triangle mPascal = new Triangle();

  /** Construct the sequence. */
  public A268978() {
    super();
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      for (int j = 0; j <= n; ++j) {
        mPascal.next();
      }
    }
    final Z modulus = Z.valueOf(k + 1L);
    // Reuse the previous row's total unless the column is new.
    final int firstRow = k < n ? n : 0;
    long count = 0;
    for (int row = firstRow; row <= n; ++row) {
      for (int j = 0; j <= row; ++j) {
        if (mPascal.get(row, j).mod(modulus).isZero()) {
          ++count;
        }
      }
    }
    return get(n - 1, k).add(count);
  }
}
