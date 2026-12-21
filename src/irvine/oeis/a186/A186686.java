package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A186686 Triangle T(n,k) of the coefficients [x^n] x^k*(x^5+3*x^4+4*x^3+3*x^2+2*x+1)^k, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A186686 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A186686() {
    super(1, 1, 1, (n, k) ->
      Integers.SINGLETON.sum(k, n, s -> Functions.BINOMIAL.z(Z.valueOf(s), Z.valueOf(n).subtract(s))
        .multiply(Integers.SINGLETON.sum(0, k, j -> Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(s).subtract(Z.THREE.multiply(k)).add(Z.TWO
        .multiply(j))))))));
  }
}
