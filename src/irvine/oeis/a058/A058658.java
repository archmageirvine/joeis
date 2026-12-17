package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A058658 McKay-Thompson series of class 38a for Monster.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A058658 extends A058549 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(super::next, 4);

  @Override
  public Z next() {
    return mRoot.get();
  }
}
