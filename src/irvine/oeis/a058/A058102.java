package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.a007.A007251;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A058102 McKay-Thompson series of class 10a for Monster.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A058102 extends A007251 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(super::next, 16);

  {
    setOffset(0);
  }

  @Override
  public Z next() {
    return mRoot.get();
  }
}
