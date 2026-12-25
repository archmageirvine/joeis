package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A109042 Square array read by antidiagonals: A(n, k) = lcm(n, k) for n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A109042 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A109042() {
    super(0, 0, 0, 1, (n, k) -> n == 0 || k == 0 ? Z.ZERO : Functions.LCM.z(Z.valueOf(n), Z.valueOf(k)));
  }
}
