package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A093518 Number of ways of representing n as the sum of two (not necessarily distinct) generalized pentagonal numbers.
 * @author Gregory Morse
 */
public class A093518 extends Sequence0 {

  private final SparseAdditiveCounts mOrdered = new SparseAdditiveCounts(0, false,
    A093518::pentagonal, A093518::pentagonal);
  private long mN = -1;

  private static long pentagonal(final int k) {
    final long m = (k + 1L) / 2;
    return m * (3 * m + ((k & 1) == 0 ? 1 : -1)) / 2;
  }

  @Override
  public Z next() {
    final Z ordered = mOrdered.next();
    ++mN;
    // The diagonal is present precisely when n/2 is generalized pentagonal.
    final boolean diagonal = (mN & 1) == 0 && Z.valueOf(mN).multiply(12).add(1).isSquare();
    return (diagonal ? ordered.add(1) : ordered).divide2();
  }
}
