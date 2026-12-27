package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A330861 Number of ways to represent n as a sum of 2 triangular numbers and a perfect square.
 * @author Gregory Morse
 */
public class A330861 extends Sequence0 {

  private final SparseAdditiveCounts mOrdered = new SparseAdditiveCounts(0, false,
    k -> k * (k + 1L) / 2, k -> k * (k + 1L) / 2, k -> (long) k * k);
  private final SparseAdditiveCounts mDiagonal = new SparseAdditiveCounts(0, false,
    k -> k * (k + 1L), k -> (long) k * k);

  @Override
  public Z next() {
    return mOrdered.next().add(mDiagonal.next()).divide2();
  }
}
