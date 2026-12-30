package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A131219 Triangle read by rows: T(n, k) = A047999(n, k)*A131218(n-k, k).
 * @author Gregory Morse
 */
public class A131219 extends LambdaTriangle {

  /** Construct the sequence. */
  public A131219() {
    super(0, (n, k) -> (n & k) == k && A131218.disjoint(n - k, k) ? Z.ONE : Z.ZERO);
  }
}
