package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A386790 Triangle read by rows: T(n, k) = n/k if k divides n else 0 for k &gt; 0, T(n, 0) = 0^n.
 * @author Gregory Morse
 */
public class A386790 extends LambdaTriangle {

  /** Construct the sequence. */
  public A386790() {
    super(0, (n, k) -> k == 0 ? Z.ZERO.pow(n) : n % k == 0 ? Z.valueOf(n / k) : Z.ZERO);
  }
}
