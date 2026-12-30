package irvine.oeis.a397;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A397242 O.g.f. satisfies A(x) = exp( x + Sum_{n&gt;=2} (n^2-1) * a(n)*x^n / n^2 ).
 * @author Gregory Morse
 */
public class A397242 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();
  private final int mC;

  /**
   * Construct the series.
   * @param c scale of the quadratic weight
   */
  protected A397242(final int c) {
    mC = c;
  }

  /** Construct the sequence. */
  public A397242() {
    this(1);
  }

  @Override
  public Z next() {
    // mLog contains the coefficients of c*x*A'/A. Isolate a(n) in A*mLog.
    final int n = mA.size();
    if (n < 2) {
      mA.add(Z.ONE);
      mLog.add(Z.valueOf((long) mC * n));
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(mLog.get(k).multiply(mA.get(n - k)));
    }
    final Z a = sum.multiply(n);
    mA.add(a);
    mLog.add(a.multiply((long) mC * n).subtract(sum));
    return a;
  }
}
