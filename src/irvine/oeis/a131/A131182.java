package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A131182 Table T(n,k) = n!*k^n, read by upwards antidiagonals.
 * @author Gregory Morse
 */
public class A131182 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A131182() {
    super(0, 0, 0, 1, (n, k) -> Functions.FACTORIAL.z(n).multiply(Z.valueOf(k).pow(n)));
  }
}
