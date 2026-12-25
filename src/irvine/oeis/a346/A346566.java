package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.IncreasingPartCompositions;

/**
 * A346566 Number of compositions (ordered partitions) of n^4 into fourth powers.
 * @author Gregory Morse
 */
public class A346566 extends Sequence0 {
  private final IncreasingPartCompositions mCounts = new IncreasingPartCompositions(new LambdaSequence(1, n -> Z.valueOf(n).pow(4)));
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.a(Z.valueOf(++mN).pow(4).longValueExact());
  }
}
