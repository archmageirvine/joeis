package irvine.oeis.a145;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A145890 Triangle read by rows: T(n,k) = B(k)C(n-k), where B(j) is the central binomial coefficient binomial(2j,j) (A000984) and C(j) is the Catalan number binomial(2j,j)/(j+1) (A000108); 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A145890 extends LambdaTriangle {

  /** Construct the sequence. */
  public A145890() {
    super(0, (n, k) -> Binomial.binomial(2L * k, k).multiply(Functions.CATALAN.z(n - k)));
  }
}
