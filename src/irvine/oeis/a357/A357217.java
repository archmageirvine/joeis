package irvine.oeis.a357;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.Permutation;

/**
 * A357217 Array read by descending antidiagonals: T(n,k) is the number of cycles of the permutation given by the order of elimination in the Josephus problem for n numbers and a count of k; n, k &gt;= 1.
 * @author Gregory Morse
 */
public class A357217 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A357217() {
    super(1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return Z.valueOf(Permutation.countCycles(Josephus.permutation(n, j -> k)));
  }
}
