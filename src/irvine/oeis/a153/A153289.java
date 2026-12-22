package irvine.oeis.a153;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A153289 A triangular sequence designed with row sums near 3^n: t(n,m)=If[m == 0 || m == n, Floor[3^n/2^n], Floor[(3^n/2^n)*Binomial[n, m]] + 1].
 * @author Gregory Morse
 */
public class A153289 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A153289() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? new Q(Z.THREE.pow(n),
        Z.ONE.shiftLeft(n)).floor() : new Q(Z.THREE.pow(n), Z.ONE.shiftLeft(n))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).floor().add(1));
  }
}
