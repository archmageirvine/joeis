package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A112327 Triangle read by rows: T(n,k)=k^3*2^k*binomial(2n-k,n-k)/(2n-k) (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A112327 extends LambdaTriangle {

  /** Construct the sequence. */
  public A112327() {
    super(1, 1, 1, (n, k) -> Functions.BINOMIAL.z(2L * n - k, n - k).multiply(Z.valueOf(k).pow(3))
      .shiftLeft(k).divide(2L * n - k));
  }
}
