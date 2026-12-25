package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176152 Triangle, read by rows, T(n, k) = 2*binomial(n, k)*binomial(n+1, k)/(k+1) - (k! - n! + (n-k)!).
 * @author Gregory Morse
 */
public class A176152 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176152() {
    super(0, 0, 0, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(2).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k))), Z.valueOf(k).add(1)).subtract(Functions.FACTORIAL.z(k).subtract(Functions.FACTORIAL.z(n)).add(Functions.FACTORIAL.z(Z.valueOf(n).subtract(k)))).toZ());
  }
}
