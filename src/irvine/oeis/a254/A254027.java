package irvine.oeis.a254;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A254027 Table T(n,k) = 3^n - 2^k read by antidiagonals.
 * @author Gregory Morse
 */
public class A254027 extends LambdaArray {

  /** Construct the sequence. */
  public A254027() {
    super(0, 0, 0, 1, (n, k) -> Z.THREE.pow(n).subtract(Z.ONE.shiftLeft(k)));
  }
}
