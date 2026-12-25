package irvine.oeis.a163;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A163939 Triangle related to the o.g.f.s. of the right hand columns of A163934 (E(x,m=4,n)).
 * @author Gregory Morse
 */
public class A163939 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A163939() {
    super(1, 1, 1, (n, m) -> Integers.SINGLETON.sum(0, Z.valueOf(m).subtract(1).longValueExact(), k -> Z.NEG_ONE.pow(Z.valueOf(n).add(k).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(m).subtract(k).add(2), Z.THREE)).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).add(2), Z.valueOf(k))).multiply(Functions.STIRLING1.z(Z.valueOf(m).add(n).subtract(k).add(1), Z.valueOf(m).subtract(k).add(2)))));
  }
}
