package irvine.oeis.a061;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A061159 Numerators in expansion of Euler transform of b(n) = 1/2.
 * @author Sean A. Irvine
 */
public class A061159 extends Sequence0 {

  private final List<Q> mA = new ArrayList<>();
  private final int mD;

  protected A061159(final int d) {
    mD = d;
  }

  /** Construct the sequence. */
  public A061159() {
    this(2);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Q.ONE);
      return Z.ONE;
    }
    // With P the pentagonal number series and F = P^(-1/d), d P F' = -P' F.
    Q sum = Q.ZERO;
    for (long k = 1; k * (3 * k - 1) / 2 <= n; ++k) {
      for (long j = k * (3 * k - 1) / 2; j <= n && j <= k * (3 * k + 1) / 2; j += k) {
        sum = sum.signedAdd((k & 1) == 1, mA.get(n - (int) j).multiply(mD * (n - j) + j));
      }
    }
    final Q term = sum.divide((long) mD * n);
    mA.add(term);
    return term.num();
  }
}
