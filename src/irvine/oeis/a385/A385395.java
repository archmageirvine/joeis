package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A385395 Triangle read by rows: T(n, k) = [A047999(n, k) = 1 or A385456(n, k) = 1], where [.] is the Iverson bracket.
 * @author Gregory Morse
 */
public class A385395 extends LambdaTriangle {

  /** Construct the sequence. */
  public A385395() {
    super(0, (n, k) -> (n & k) == k || (n % 3 >= k % 3 && (~(n / 3) & (k / 3)) == 0) ? Z.ONE : Z.ZERO);
  }
}
