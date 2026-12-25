package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A220883 Triangle read by rows: row n gives coefficients of expansion of Product_{k = 1..n-1} ((n + 1)*x + k), starting with lowest power.
 * @author Gregory Morse
 */
public class A220883 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A220883() {
    super(1, 1, 1, (n, k) -> Z.NEG_ONE.pow(Z.valueOf(n).subtract(k)).multiply(Z.valueOf(n).add(1).pow(Z.valueOf(k).subtract(1))).multiply(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
