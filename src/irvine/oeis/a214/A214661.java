package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A214661 Odd numbers obtained by transposing the left half of A176271 into rows of a triangle: T(n,k) = A176271(n - 1 + k, k), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A214661 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A214661() {
    super(1, 1, 1, (n, k) -> Z.valueOf(n).add(k).square().subtract(Z.THREE.multiply(n)).subtract(k).add(1));
  }
}
