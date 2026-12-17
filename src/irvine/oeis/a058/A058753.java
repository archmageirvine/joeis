package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A058753 McKay-Thompson series of class 76a for Monster.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A058753 extends A058657 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(super::next, 0);

  @Override
  public Z next() {
    return mRoot.get();
  }
}
