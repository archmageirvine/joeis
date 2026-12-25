package irvine.oeis.a350;

import irvine.math.MemoryFunction1;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;
import java.util.List;

/**
 * A350452 Number T(n,k) of endofunctions on [n] with exactly k connected components and no fixed points; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=floor(n/2), read by rows.
 * @author Gregory Morse
 */
public class A350452 extends Sequence0 {

  private final A350446 mSource = new A350446();
  private final List<Z[]> mRows = new ArrayList<>();
  private final MemoryFunction1<Z> mInverse = new MemoryFunction1<>() {
    @Override
    protected Z compute(final int n) {
      return n == 0 ? Z.ONE : Z.valueOf(n - 1L).pow(n - 1);
    }
  };
  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == 0) {
      final Z[] row = new Z[mN / 2 + 1];
      for (int j = 0; j < row.length; ++j) {
        row[j] = mSource.next();
      }
      mRows.add(row);
    }
    // Multiplication by exp(-T(x)) removes the set of fixed-point
    // components. Its j-th EGF coefficient is -(j-1)^(j-1) for j>0.
    Z result = mRows.get(mN)[mK];
    for (int j = 1; j <= mN - 2 * mK; ++j) {
      result = result.subtract(Binomial.binomial(mN, j).multiply(mInverse.get(j)).multiply(mRows.get(mN - j)[mK]));
    }
    if (++mK > mN / 2) {
      ++mN;
      mK = 0;
    }
    return result;
  }
}
