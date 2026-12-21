package irvine.oeis.a177;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A177810 Triangle binomial(6*n,6*m), 0 &lt;= m &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A177810 extends LambdaTriangle {

  /** Construct the sequence. */
  public A177810() {
    super(0, (n, k) -> Binomial.binomial(6L * n, 6L * k));
  }
}
