package irvine.oeis.a212;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A212370 G.f.: 1 = Sum_{n&gt;=0} a(n)*x^n * [ Sum_{k=0..n+1} binomial(n+1, k)^2*(-x)^k ]^2.
 * @author Gregory Morse
 */
public class A212370 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Series<Z>> mTerms = new ArrayList<>();
  private final int mPower;

  protected A212370(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A212370() {
    this(2);
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    Z sum = mPower < 0 || n == 0 ? Z.ONE : Z.ZERO;
    for (int j = 0; j < n; ++j) {
      sum = sum.signedAdd(mPower < 0, mTerms.get(j).coeff(n - j));
    }
    final int degree = mPower < 0 ? n : n + 1;
    final Z[] row = new Z[degree + 1];
    for (int k = 0; k <= degree; ++k) {
      row[k] = Functions.BINOMIAL.z(degree, k).square().multiply((k & 1) == 0 ? 1 : -1);
    }
    final Series<Z> f = RING.create(row);
    mTerms.add(mPower < 0 ? RING.inverse(f) : RING.multiply(RING.pow(f, mPower), sum));
    return sum;
  }
}
