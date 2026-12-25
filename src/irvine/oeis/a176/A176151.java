package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176151 Triangle T(n, k) = 2*(n+1 - mod(n, k+1) - mod(n, n-k+1) ) + (n! - k! - (n-k)!) read by rows.
 * @author Gregory Morse
 */
public class A176151 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176151() {
    super(0, 0, 0, (n, k) -> Z.valueOf(n).add(1).subtract(Z.valueOf(n).mod(Z.valueOf(k).add(1))).subtract(Z.valueOf(n).mod(Z.valueOf(n).subtract(k).add(1))).multiply(2).add(Functions.FACTORIAL.z(n).subtract(Functions.FACTORIAL.z(k)).subtract(Functions.FACTORIAL.z(Z.valueOf(n).subtract(k)))));
  }
}
