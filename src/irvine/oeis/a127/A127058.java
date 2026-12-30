package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.a321.A321964;

/**
 * A127058 Triangle, read by rows, defined by: T(n,k) = Sum_{j=0..n-k-1} T(j+k,k)*T(n-j,k+1) for n &gt; k &gt;= 0, with T(n,n) = n+1.
 * @author Gregory Morse
 */
public class A127058 extends A321964 {

  @Override
  protected Z entry(final int n, final int k) {
    return get(k + 2, n - k).multiply(k + 1);
  }
}
