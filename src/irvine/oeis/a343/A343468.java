package irvine.oeis.a343;

import java.util.function.IntFunction;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A343468 G.f.: 1 + 1*x/(1 + 2*x^2/(1 + 3*x^3/(1 + 4*x^4/(1 + 5*x^5/(1 + ...))))).
 * @author Gregory Morse
 */
public class A343468 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final IntFunction<Z> mWeight;
  private int mN = -1;

  protected A343468(final IntFunction<Z> weight) {
    mWeight = weight;
  }

  /** Construct the sequence. */
  public A343468() {
    this(Z::valueOf);
  }

  @Override
  public Z next() {
    Series<Z> f = RING.one();
    for (int k = ++mN; k > 0; --k) {
      f = RING.add(RING.one(), RING.divide(RING.monomial(mWeight.apply(k), k), f));
    }
    return f.coeff(mN);
  }
}
