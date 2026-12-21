package irvine.oeis.a177;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A177808 Triangle T(n,m) = binomial(4*n, 4*m), 0 &lt;= m &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A177808 extends LambdaTriangle {

  /** Construct the sequence. */
  public A177808() {
    super(0, (n, k) -> Binomial.binomial(4L * n, 4L * k));
  }
}
