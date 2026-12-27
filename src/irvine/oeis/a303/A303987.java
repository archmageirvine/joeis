package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A303987 Triangle read by rows: T(n, k) = (binomial(n,k)*binomial(n+k,k))^2 =  A063007(n, k)^2, for n &gt;= 0, k = 0..n.
 * @author Gregory Morse
 */
public class A303987 extends LambdaTriangle {

  /** Construct the sequence. */
  public A303987() {
    super(0, (n, k) -> Functions.BINOMIAL.z(n, k).multiply(Functions.BINOMIAL.z(n + k, k)).square());
  }
}
