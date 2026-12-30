package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A347034 Triangle read by columns: T(n,k) is the number of functions from an n-element set to a k-element set that are not one-to-one, k&gt;=n&gt;=1.
 * @author Gregory Morse
 */
public class A347034 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A347034() {
    super(1, 1, 1, (n, k) -> Z.valueOf(n).pow(k).subtract(Functions.FALLING_FACTORIAL.z(n, k)));
  }
}
