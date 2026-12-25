package irvine.oeis.a212;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A212207 Triangle read by rows: coefficients of polynomials p_{n,n-1}(x) arising in enumeration of two-line arrays.
 * @author Gregory Morse
 */
public class A212207 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A212207() {
    super(0, 0, 0, (n, m) -> Rationals.SINGLETON.sum(0, m, k -> new Q(Z.valueOf(k).add(1), Z.valueOf(n).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(m).add(1))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(m).subtract(k))).multiply(new Q(Z.NEG_ONE.pow(k).add(1), 2))).toZ());
  }
}
