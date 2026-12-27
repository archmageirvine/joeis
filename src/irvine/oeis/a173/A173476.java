package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A173476 Triangle T(n, k) = 1 + (k!)^2 - 2*k!*(n-k)! + ((n-k)!)^2, read by rows.
 * @author Gregory Morse
 */
public class A173476 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A173476() {
    super(0, 0, 0, (n, k) -> Functions.FACTORIAL.z(Z.valueOf(n).subtract(k)).subtract(Functions.FACTORIAL.z(k)).square().add(1));
  }
}
