package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A238207 Square array T(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where T(0,k) is A032766(k) and T(n,k) = 3*T(n-1,k) + 2 for n&gt;0.
 * 3*T(n-1,k) + 2 for n&gt;0.
 * @author Gregory Morse
 */
public class A238207 extends LambdaArray {

  /** Construct the sequence. */
  public A238207() {
    super(0, (n, k) -> Z.THREE.pow(n).multiply(3L * (k / 2) + (k & 1) + 1).subtract(1));
  }
}
