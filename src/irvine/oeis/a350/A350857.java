package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A350857 Number of ways to write n as 2*w^4 + x^4 + y^2 + z^2, where w,x,y,z are nonnegative integers with w or x a square.
 * @author Gregory Morse
 */
public class A350857 extends Sequence0 {

  private final SparseAdditiveCounts mW = new SparseAdditiveCounts(0, true,
    k -> 2 * fourth(k) * fourth(k), A350857::fourth);
  private final SparseAdditiveCounts mX = new SparseAdditiveCounts(0, true,
    k -> 2 * fourth(k), k -> fourth(k) * fourth(k));
  private final SparseAdditiveCounts mBoth = new SparseAdditiveCounts(0, true,
    k -> 2 * fourth(k) * fourth(k), k -> fourth(k) * fourth(k));

  private static long fourth(final int k) {
    final long square = (long) k * k;
    return square * square;
  }

  @Override
  public Z next() {
    return mW.next().add(mX.next()).subtract(mBoth.next());
  }
}
