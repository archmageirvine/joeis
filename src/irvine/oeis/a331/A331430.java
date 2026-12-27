package irvine.oeis.a331;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A331430 Triangle read by rows: T(n, k) = (-1)^(k+1)*binomial(n,k)*binomial(n+k,k) (n &gt;= k &gt;= 0).
 * @author Gregory Morse
 */
public class A331430 extends LambdaTriangle {

  /** Construct the sequence. */
  public A331430() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(Binomial.binomial(n + k, k)).multiply((k & 1) == 0 ? -1 : 1));
  }
}
