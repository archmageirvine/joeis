package irvine.oeis.a135;

import irvine.math.LambdaTermCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A135501
 * @author Gregory Morse
 */
public class A135501 extends Sequence0 {

  private final LambdaTermCounts mCounts = new LambdaTermCounts(LambdaTermCounts.VariableSize.UNIT);
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.get(++mN, 0);
  }
}
