package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A302355 a(n) = coefficient of x^n in the n-th iteration (n-fold self-composition) of the g.f. of triangular numbers (A000217).
 * @author Gregory Morse
 */
public class A302355 extends Sequence1 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private final Series<Q> mFunction;
  private final boolean mOddEgf;
  private int mN = 0;

  protected A302355(final String function, final boolean oddEgf) {
    mFunction = SeriesParser.parse(function);
    mOddEgf = oddEgf;
  }

  @Override
  public Z next() {
    ++mN;
    final int k = mOddEgf ? 2 * mN - 1 : mN;
    final Polynomial<Q> f = RING.empty();
    for (int j = 0; j <= k; ++j) {
      f.add(mFunction.coeff(j));
    }
    Polynomial<Q> iterate = f;
    for (int j = 1; j < mN; ++j) {
      iterate = RING.substitute(f, iterate, k);
    }
    return iterate.coeff(k).multiply(mOddEgf ? Functions.FACTORIAL.z(k) : Z.ONE).toZ();
  }

  /** Construct the sequence. */
  public A302355() {
    this("x/(1-x)^3", false);
  }
}
