package irvine.oeis.a220;

import irvine.math.LambdaTermCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A220894 Number of closed lambda-terms of size n with size 0 for the variables.
 * @author Gregory Morse
 */
public class A220894 extends Sequence0 {

  private final LambdaTermCounts mCounts = new LambdaTermCounts(LambdaTermCounts.VariableSize.ZERO);
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.get(++mN, 0);
  }
}
