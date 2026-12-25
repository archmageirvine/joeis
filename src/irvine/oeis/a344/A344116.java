package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A344116 Triangle read by rows: T(n,k) is the number of relations from an n-element set to a k-element set that are not onto functions.
 * @author Gregory Morse
 */
public class A344116 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A344116() {
    super(1, 1, 1, (n, k) -> Z.TWO.pow(Z.valueOf(n).multiply(k)).subtract(Functions.FACTORIAL.z(k).multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k)))));
  }
}
