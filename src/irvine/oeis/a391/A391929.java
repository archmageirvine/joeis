package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A391929 Number of fixed points on row n of triangle A391930.
 * @author Gregory Morse
 */
public class A391929 extends Sequence0 {

  private final PrimorialFixedPoints mFixed = new PrimorialFixedPoints();
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    return Z.valueOf(mFixed.advance().size());
  }
}
