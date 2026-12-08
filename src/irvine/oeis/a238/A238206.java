package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A238206 Square array T(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where T(0,k) is A007494(k) and T(n,k) = 3*T(n-1,k) + 1 for n&gt;0.
 * 3*T(n-1,k) + 1 for n&gt;0.
 * @author Gregory Morse
 */
public class A238206 extends LambdaArray {

  /** Construct the sequence. */
  public A238206() {
    super(0, (n, k) -> Z.THREE.pow(n).multiply((6L * k + 1 - ((k & 1) == 0 ? 1 : -1)) / 2 + 1)
      .subtract(1).divide2());
  }
}
