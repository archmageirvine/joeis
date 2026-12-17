package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A058560 McKay-Thompson series of class 20e for Monster.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A058560 extends A058103 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(super::next, 4);

  @Override
  public Z next() {
    return mRoot.get();
  }
}
