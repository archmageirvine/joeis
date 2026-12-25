package irvine.oeis.a163;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A163932 Triangle related to the asymptotic expansion of E(x,m=3,n).
 * @author Gregory Morse
 */
public class A163932 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A163932() {
    super(1, 1, 1, (n, m) -> Z.NEG_ONE.pow(Z.valueOf(n).add(m)).multiply(Functions.BINOMIAL.z(Z.valueOf(m).add(1), Z.TWO)).multiply(Functions.STIRLING1.z(Z.valueOf(n).add(1), Z.valueOf(m).add(1))));
  }
}
