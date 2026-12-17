package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A058559 McKay-Thompson series of class 20d for Monster.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A058559 extends A058098 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(super::next, 0);

  @Override
  public Z next() {
    return mRoot.get();
  }
}
