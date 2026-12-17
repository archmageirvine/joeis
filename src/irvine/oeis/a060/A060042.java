package irvine.oeis.a060;

import irvine.math.z.Z;
import irvine.oeis.a065.A065409;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A060042 G.f.: V(x)^(1/4), where V(x) = Sum_{n &gt;= 0} A065409(n)*x^n.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A060042 extends A065409 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(new IntegerSeriesSquareRoot(super::next, 0), 0);

  @Override
  public Z next() {
    return mRoot.get();
  }
}
