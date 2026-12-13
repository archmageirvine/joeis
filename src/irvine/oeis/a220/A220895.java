package irvine.oeis.a220;

import irvine.math.LambdaTermCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A220895 Number of closed lambda-terms of size n with at most 1 free de Bruijn index.
 * @author Gregory Morse
 */
public class A220895 extends Sequence0 {

  private final LambdaTermCounts mCounts = new LambdaTermCounts(LambdaTermCounts.VariableSize.ZERO);
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.get(++mN, 1);
  }
}
