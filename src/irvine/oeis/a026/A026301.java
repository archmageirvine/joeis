package irvine.oeis.a026;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a065.A065409;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A026301 Expansion of g.f. sqrt(V(x)), where V(x) = Sum_{n &gt;= 0} A065409(n)*x^n.
 * @author Sean A. Irvine
 */
public class A026301 extends Sequence0 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(new A065409()::next, 0);

  @Override
  public Z next() {
    return mRoot.get();
  }
}
