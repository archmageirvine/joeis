package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A374560 Square array A(n, k), n, k &gt;= 0, read by antidiagonals; A(n, k) = A005836(n+1) + A005836(k+1).
 * @author Gregory Morse
 */
public class A374560 extends LambdaTriangle {

  /** Construct the sequence. */
  public A374560() {
    super(0, (n, k) -> new Z(Integer.toBinaryString(k), 3).add(new Z(Integer.toBinaryString(n - k), 3)));
  }
}
