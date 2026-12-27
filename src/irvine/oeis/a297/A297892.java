package irvine.oeis.a297;

import irvine.math.group.SubspaceDecompositions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A297892 Triangle read by rows.  T(n,k) is the number of n X n diagonalizable matrices over GF(3) that have rank k, 0 &lt;= k &lt;= n, n &gt;= 0.
 * @author Gregory Morse
 */
public class A297892 extends Triangle {

  private final SubspaceDecompositions mDecompositions = new SubspaceDecompositions(3);

  @Override
  protected Z compute(final int n, final int k) {
    return mDecompositions.split(n, k).multiply(mDecompositions.count(k, 2, false));
  }
}
