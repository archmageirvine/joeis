package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A284861 Triangle read by rows: T(n, k) = S2[3,1](n, k)*k! with the Sheffer triangle S2[3,1] = (exp(x), exp(3*x) -1) given in A282629.
 * @author Gregory Morse
 */
public class A284861 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A284861() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, k, m -> Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(m))
        .multiply(Z.NEG_ONE.pow(Z.valueOf(k).subtract(m))).multiply(Z.THREE.multiply(m).add(1).pow(n))));
  }
}
