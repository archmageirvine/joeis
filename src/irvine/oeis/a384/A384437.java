package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A384437 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) is the n-th q-Catalan number for q=k.
 * @author Gregory Morse
 */
public class A384437 extends LambdaArray {

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : A384282.catalan(n, k);
  }

  /** Construct the sequence. */
  public A384437() {
    super(0, A384282::catalan);
  }
}
