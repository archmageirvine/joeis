package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A058741 McKay-Thompson series of class 66a for Monster.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A058741 extends A058637 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(super::next, 0);

  @Override
  public Z next() {
    return mRoot.get();
  }
}
