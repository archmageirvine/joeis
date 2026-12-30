package irvine.oeis.a402;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A402878 Square array A(n, k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards: A(n, k) is the number of pairs of integer partitions (lambda, mu) with |lambda| = n + k, |mu| = n and lambda_1 &gt;= mu_1 &gt;= lambda_2 &gt;= mu_2 &gt;= ... &gt;= 0 (equivalently, the skew diagram lambda / mu is a horizontal strip of size k).
 * @author Gregory Morse
 */
public class A402878 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A402878() {
    super(new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (k == 0) {
          return Functions.PARTITIONS.z(n);
        }
        return k > n ? get(n, n) : get(n, k - 1).add(get(n - k, k));
      }
    });
  }
}
