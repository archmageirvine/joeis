package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A291137 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of inverse of k-th cyclotomic polynomial.
 * @author Gregory Morse
 */
public class A291137 extends EulerProductArray {

  /** Construct the sequence. */
  public A291137() {
    super(0, (k, j, r) -> k > 0 && k % j == 0 ? Functions.MOBIUS.z(k / j) : Z.ZERO);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return k == 1 ? Z.NEG_ONE : super.matrixElement(n, k);
  }
}
