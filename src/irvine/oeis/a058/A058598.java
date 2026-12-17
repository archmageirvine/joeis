package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.a034.A034318;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A058598 McKay-Thompson series of class 26a for Monster.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A058598 extends A034318 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(super::next, 6);

  @Override
  public Z next() {
    return mRoot.get();
  }
}
