package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006577;

/**
 * A143812 Maximal number of halving and tripling steps to reach 1 in '3x+1' problem for range (1, ..., n).
 * @author Gregory Morse
 */
public class A143812 extends Sequence1 {

  private final A006577 mSteps = new A006577();
  private Z mMax = Z.ZERO;

  @Override
  public Z next() {
    mMax = mMax.max(mSteps.next().add(1));
    return mMax;
  }
}
