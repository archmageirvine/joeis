package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A349269 Triangle read by rows, T(n, k) = (n - k)! * k! / floor(k / 2)! ^ 2.
 * @author Gregory Morse
 */
public class A349269 extends LambdaTriangle {

  /** Construct the sequence. */
  public A349269() {
    super(0, (n, k) -> Functions.FACTORIAL.z(n - k).multiply(Functions.FACTORIAL.z(k)).divide(Functions.FACTORIAL.z(k / 2).square()));
  }
}
