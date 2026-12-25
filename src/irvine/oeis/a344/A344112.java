package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A344112 Triangle read by rows: T(n,k) is the number of relations from an n-element set to a k-element set that are not functions.
 * @author Gregory Morse
 */
public class A344112 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A344112() {
    super(1, 1, 1, (n, k) -> Z.TWO.pow(Z.valueOf(n).multiply(k)).subtract(Z.valueOf(k).pow(n)));
  }
}
