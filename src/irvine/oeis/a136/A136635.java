package irvine.oeis.a136;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A136635 Triangle, read by rows, where T(n,k) = C(n,k) * C(2^k*3^(n-k), n) for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A136635 extends LambdaTriangle {

  /** Construct the sequence. */
  public A136635() {
    super(0, (n, k) -> Binomial.binomial(n, k)
      .multiply(Binomial.binomial(Z.THREE.pow(n - k).shiftLeft(k), Z.valueOf(n))));
  }
}
