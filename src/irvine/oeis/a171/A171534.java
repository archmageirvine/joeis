package irvine.oeis.a171;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A171534 Triangle read by rows: T(n,k)=binomial(2*n*k+k,2)/(2*n+1).
 * @author Gregory Morse
 */
public class A171534 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A171534() {
    super(1, 1, 1, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).multiply(k).add(k), Z.valueOf(2)), Z.valueOf(2).multiply(n).add(1)).toZ());
  }
}
