package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A154987 Triangle read by rows: T(n,k) = t(n,k) + t(n,n-k), where t(n,k) = 2*(n!/k!)*(2*(n + k) - 1).
 * @author Gregory Morse
 */
public class A154987 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A154987() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(k)).multiply(Z.TWO.multiply(n).add(Z.TWO.multiply(k)).subtract(1)).add(Functions.FACTORIAL.z(k).multiply(Z.FOUR.multiply(n).subtract(Z.TWO.multiply(k)).subtract(1)))));
  }
}
