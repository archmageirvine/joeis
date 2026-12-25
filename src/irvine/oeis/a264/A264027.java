package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A264027 Triangle read by rows: T(n, k) = Sum_{t=k..n-2} (-1)^(t-k)*(n-t)!*binomial(t,k)*binomial(n-2,t).
 * @author Gregory Morse
 */
public class A264027 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A264027() {
    super(2, 2, 0, (n, k) -> Integers.SINGLETON.sum(k, Z.valueOf(n).subtract(2).longValueExact(), t -> Z.NEG_ONE.pow(Z.valueOf(t).subtract(k)).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(t))).multiply(Functions.BINOMIAL.z(Z.valueOf(t), Z.valueOf(k))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(2), Z.valueOf(t)))));
  }
}
