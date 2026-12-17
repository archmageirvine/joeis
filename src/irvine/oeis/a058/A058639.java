package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.a152.A152944;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A058639 McKay-Thompson series of class 34a for the Monster group.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A058639 extends A152944 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(super::next, 0);

  {
    setOffset(0);
  }

  @Override
  public Z next() {
    return mRoot.get();
  }
}
