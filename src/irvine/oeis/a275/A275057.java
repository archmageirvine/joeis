package irvine.oeis.a275;

import irvine.math.LambdaTermCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A275057 Numbers of closed lambda terms of natural size n.
 * @author Gregory Morse
 */
public class A275057 extends Sequence0 {

  private final LambdaTermCounts mCounts = new LambdaTermCounts(LambdaTermCounts.VariableSize.INDEX);
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.get(++mN, 0);
  }
}
