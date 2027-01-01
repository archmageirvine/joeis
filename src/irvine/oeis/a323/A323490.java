package irvine.oeis.a323;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A323490 Numerators of the sequence c(n) satisfying Sum_{k=0..n} c(k)/(n+k+1) = 0 with c(0)=1.
 * @author Gregory Morse
 */
public class A323490 extends Sequence0 {

  private final List<Q> mA = new ArrayList<>();
  private final boolean mNumerator;

  protected A323490(final boolean numerator) {
    mNumerator = numerator;
  }

  /** Construct the sequence. */
  public A323490() {
    this(true);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    Q sum = Q.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(mA.get(k).divide(n + k + 1));
    }
    final Q value = n == 0 ? Q.ONE : sum.multiply(-2L * n - 1);
    mA.add(value);
    return mNumerator ? value.num() : value.den();
  }
}
