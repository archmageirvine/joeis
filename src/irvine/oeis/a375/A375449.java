package irvine.oeis.a375;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A375449 Expansion of g.f. A(x) satisfying [x^n] x*A'(x) / (1 - n*A(x)) = n^(n+1) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A375449 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>();

  protected Z target(final int n) {
    return Z.valueOf(n).pow(n);
  }

  @Override
  public Z next() {
    final int n = mA.size() + 1;
    // Multiply D = x*A'/(1-n*A) by its denominator to recover D below degree n.
    final Z[] d = new Z[n];
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = Z.ZERO;
      for (int j = 1; j < k; ++j) {
        sum = sum.add(mA.get(j - 1).multiply(d[k - j]));
      }
      if (k < n) {
        d[k] = mA.get(k - 1).multiply(k).add(sum.multiply(n));
      }
    }
    final Z result = target(n).subtract(sum);
    mA.add(result);
    return result;
  }
}
