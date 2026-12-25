package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A155170 Triangle T(n, k) = k! - n! + (n-k)! read by rows.
 * @author Gregory Morse
 */
public class A155170 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A155170() {
    super(0, 0, 0, (n, k) -> Functions.FACTORIAL.z(k).add(Functions.FACTORIAL.z(n - k)).subtract(Functions.FACTORIAL.z(n)));
  }
}
