package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A130469 Triangular array read by rows: T(j,k) = k*(j-k)! for k &lt; j, T(j,k) = 1 for k = j; 1 &lt;= k &lt;= j.
 * @author Gregory Morse
 */
public class A130469 extends LambdaTriangle {

  /** Construct the sequence. */
  public A130469() {
    super(1, 1, 1, (n, k) -> k.equals(n) ? Z.ONE : Functions.FACTORIAL.z(n - k).multiply(k));
  }
}
