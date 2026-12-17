package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A058746 McKay-Thompson series of class 70a for Monster.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A058746 extends A058640 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(super::next, 2);

  @Override
  public Z next() {
    return mRoot.get();
  }
}
