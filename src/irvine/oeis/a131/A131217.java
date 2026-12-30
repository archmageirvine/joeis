package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A131217 Triangle read by rows: T(n, k) = A047999(n, k) + (n+1 mod 2)*[k=1].
 * @author Gregory Morse
 */
public class A131217 extends LambdaTriangle {

  /** Construct the sequence. */
  public A131217() {
    super(0, (n, k) -> (n & k) == k || k == 1 ? Z.ONE : Z.ZERO);
  }
}
