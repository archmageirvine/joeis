package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A128262 Inverse Moebius transform of A127899 (unsigned).
 * @author Gregory Morse
 */
public class A128262 extends LambdaTriangle {

  /** Construct the sequence. */
  public A128262() {
    super(1, 1, 1, (n, k) -> Z.valueOf((n % k == 0 ? k : 0) + (n % (k + 1) == 0 ? k + 1L : 0)));
  }
}
