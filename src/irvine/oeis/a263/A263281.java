package irvine.oeis.a263;

import irvine.math.z.Z;
import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.Sequence0;

/**
 * A263281 Fixed points of permutations A263265 and A263266.
 * @author Gregory Morse
 */
public class A263281 extends Sequence0 {

  private FixedPointPositionSequence mFixed;

  @Override
  public Z next() {
    if (mFixed == null) {
      mFixed = new FixedPointPositionSequence(0, new A263266());
    }
    return mFixed.next();
  }
}
