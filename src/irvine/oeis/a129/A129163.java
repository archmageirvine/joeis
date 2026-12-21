package irvine.oeis.a129;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A129163 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and pyramid weight k.
 * @author Gregory Morse
 */
public class A129163 extends LambdaTable {

  // G = (1-z)(1-tz) + tz(2-z)G + z(1-tz)G^2.
  private final MemoryFunction2<Integer, Z> mG = new MemoryFunction2<>() {
    private Z square(final int n, final int k) {
      Z sum = Z.ZERO;
      for (int j = 0; j <= n; ++j) {
        for (int i = 0; i <= k; ++i) {
          sum = sum.add(get(j, i).multiply(get(n - j, k - i)));
        }
      }
      return sum;
    }

    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (k < 0 || k > n) {
        return Z.ZERO;
      }
      if (n == 0 || n == 1) {
        return n.equals(k) ? Z.ONE : Z.ZERO;
      }
      final Z t = get(n - 1, k - 1).multiply2().subtract(get(n - 2, k - 1));
      return t.add(square(n - 1, k)).subtract(square(n - 2, k - 1)).add(n == 2 && k == 1 ? 1 : 0);
    }
  };

  /** Construct the sequence. */
  public A129163() {
    super(1, 1, n -> new Integer[] {1, n}, null);
    mLambda = mG::get;
  }
}
