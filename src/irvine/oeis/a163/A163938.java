package irvine.oeis.a163;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A163938 Triangle related to the o.g.f.s. of the right hand columns of A163932 (E(x, m=3, n)).
 * @author Gregory Morse
 */
public class A163938 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A163938() {
    super(1, 1, 1, (n, m) -> Integers.SINGLETON.sum(0, Z.valueOf(m).subtract(1).longValueExact(), k -> Z.NEG_ONE.pow(Z.valueOf(n).add(k).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(m).subtract(k).add(1), Z.TWO)).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).add(1), Z.valueOf(k))).multiply(Functions.STIRLING1.z(Z.valueOf(m).add(n).subtract(k), Z.valueOf(m).subtract(k).add(1)))));
  }
}
