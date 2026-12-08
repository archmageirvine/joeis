package irvine.oeis.a179;

import irvine.math.series.Series;
import irvine.math.z.Z;

/**
 * A179323 G.f.: A(x) = G(G(x)) where G(x) = x*exp( Sum_{n&gt;=1} A(x^n)/n ).
 * @author Gregory Morse
 */
public class A179323 extends A179322 {

  /** Construct the sequence. */
  public A179323() {
    super();
  }

  private final Series<Z> mComposition = composition(unitSeries());
  private int mN = -1;

  @Override
  public Z next() {
    super.next();
    return mComposition.coeff(++mN);
  }
}
