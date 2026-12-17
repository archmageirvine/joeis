package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.a007.A007253;
import irvine.oeis.gf.IntegerSeriesSquareRoot;

/**
 * A058204 McKay-Thompson series of class 10c for Monster.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A058204 extends A007253 {

  private final IntegerSeriesSquareRoot mRoot = new IntegerSeriesSquareRoot(super::next, -4);

  /** Construct the sequence. */
  public A058204() {
    super(0);
  }

  @Override
  public Z next() {
    return mRoot.get();
  }
}
