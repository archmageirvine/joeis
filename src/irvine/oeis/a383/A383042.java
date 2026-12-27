package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.a074.A074650;

/**
 * A383042 Square array A(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals downwards, where A(n,k) is the n-th term of the inverse Euler transform of j-&gt; k^(j-1).
 * @author Gregory Morse
 */
public class A383042 extends A074650 {

  @Override
  public Z matrixElement(final int n, final int k) {
    return super.matrixElement(n, k).subtract(super.matrixElement(n, k - 1));
  }
}
