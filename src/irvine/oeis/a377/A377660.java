package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A377660 Triangle read by rows: T(n, k) = (n - k)!*(n + k)!/n!.
 * @author Gregory Morse
 */
public class A377660 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A377660() {
    super(0, 0, 0, (n, k) -> new Q(Functions.FACTORIAL.z(Z.valueOf(n).subtract(k)).multiply(Functions.FACTORIAL.z(Z.valueOf(n).add(k))), Functions.FACTORIAL.z(n)).toZ());
  }
}
