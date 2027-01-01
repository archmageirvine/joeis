package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A098568 Triangle of triangular binomial coefficients, read by rows, where column k has the g.f.: 1/(1-x)^((k+1)*(k+2)/2) for k &gt;= 0.
 * @author Gregory Morse
 */
public class A098568 extends LambdaTriangle {

  /** Construct the sequence. */
  public A098568() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z((k + 1L) * (k + 2) / 2 + n - k - 1, n - k));
  }
}
