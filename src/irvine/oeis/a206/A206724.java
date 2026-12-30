package irvine.oeis.a206;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A206724 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} x^n/n! * Product_{k=0..n-1} A(u(n)^k*x), where u(n) = exp(2*Pi*I/n) is an n-th root of unity.
 * @author Gregory Morse
 */
public class A206724 extends Sequence0 {

  private final List<Q> mA = new ArrayList<>();
  private final List<Q> mLog = new ArrayList<>();
  private final boolean mEgf;

  /**
   * Construct the series.
   * @param egf use exponential normalization
   */
  protected A206724(final boolean egf) {
    mEgf = egf;
  }

  /** Construct the sequence. */
  public A206724() {
    this(true);
  }

  // Summing log A over kth roots of unity retains only multiples of k.
  private Q product(final int k, final int degree) {
    final Q[] p = new Q[degree + 1];
    p[0] = Q.ONE;
    for (int j = 1; j <= degree; ++j) {
      Q sum = Q.ZERO;
      for (int i = 1; i <= j; ++i) {
        sum = sum.add(mLog.get(i * k).multiply(p[j - i]));
      }
      p[j] = sum.divide(j);
    }
    return p[degree];
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Q.ONE);
      mLog.add(Q.ZERO);
      return Z.ONE;
    }
    Q a = Q.ZERO;
    for (int k = 1; k <= n; ++k) {
      if (n % k == 0) {
        final Q t = product(k, n / k - 1);
        a = a.add(mEgf ? t.divide(Functions.FACTORIAL.z(k)) : t);
      }
    }
    mA.add(a);
    Q log = a.multiply(n);
    for (int j = 1; j < n; ++j) {
      log = log.subtract(mLog.get(j).multiply(mA.get(n - j)));
    }
    mLog.add(log);
    return (mEgf ? a.multiply(Functions.FACTORIAL.z(n)) : a).toZ();
  }
}
