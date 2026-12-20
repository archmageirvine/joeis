package irvine.oeis.a058;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A058955 Let S(t) = 1 + s_1*t + s_2*t^2 + ... satisfy S' = -S/(2 + S); sequence gives numerators of s_n.
 * @author Sean A. Irvine
 */
public class A058955 extends Sequence0 {

  private final List<Q> mS = new ArrayList<>();

  protected Z select(final Q n) {
    return n.num();
  }

  @Override
  public Z next() {
    final int n = mS.size();
    Q t = Q.ONE;
    if (n > 0) {
      // Compare coefficients of x^(n-1) in (2 + S) S' = -S.
      t = mS.get(n - 1).negate();
      for (int k = 1; k < n; ++k) {
        t = t.subtract(mS.get(k).multiply(mS.get(n - k)).multiply(k));
      }
      t = t.divide(3L * n);
    }
    mS.add(t);
    return select(t);
  }
}
