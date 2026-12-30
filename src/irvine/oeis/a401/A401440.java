package irvine.oeis.a401;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaArray;

/**
 * A401440 Square array A(n,k) = n + 1 + k*binomial(n+1,3), n &gt;= 0, k &gt;= 0, read by antidiagonals: A(n,k) is the sum of row n of the generalized Rascal triangle with entries 1 + k*m*(n-m).
 * @author Gregory Morse
 */
public class A401440 extends LambdaArray {

  /** Construct the sequence. */
  public A401440() {
    super(0, (n, k) -> Binomial.binomial(n + 1, 3).multiply(k).add(n + 1));
  }
}
