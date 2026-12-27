package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A140819 Triangle read by rows: T(n, m) = m if 2*m = n, otherwise 2*gcd(n, m).
 * @author Gregory Morse
 */
public class A140819 extends LambdaTriangle {

  /** Construct the sequence. */
  public A140819() {
    super(0, (n, k) -> 2 * k == n ? Z.valueOf(k) : Functions.GCD.z(n, k).multiply2());
  }
}
