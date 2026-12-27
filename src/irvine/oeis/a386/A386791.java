package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A386791 Triangle read by rows: T(n, k) = (n - k)/k if k divides n - k else 0 for k &gt; 0, T(n, 0) = 0^n.
 * @author Gregory Morse
 */
public class A386791 extends LambdaTriangle {

  /** Construct the sequence. */
  public A386791() {
    super(0, (n, k) -> k == 0 ? Z.ZERO.pow(n) : n % k == 0 ? Z.valueOf(n / k - 1) : Z.ZERO);
  }
}
