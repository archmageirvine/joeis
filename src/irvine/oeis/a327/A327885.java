package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000110;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A327885 Number of set partitions of [n] such that at least one of the block sizes is 2.
 * @author Georg Fischer
 */
public class A327885 extends Sequence0 {

  private final Sequence mBell = new A000110();
  private final Sequence mNoPairs = new EgfExponentialTransform(new LambdaSequence(1, n -> n == 2 ? Z.ZERO : Z.ONE));

  @Override
  public Z next() {
    return mBell.next().subtract(mNoPairs.next());
  }
}
