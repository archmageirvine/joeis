package irvine.oeis.a268;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A268724 Square array A(i,j) = A006068(i) * A006068(j), read by antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A268724 extends LambdaTriangle {

  /** Construct the sequence. */
  public A268724() {
    super(1, 0, 0, (n, k) -> Functions.GRAY_DECODE.z(n - k + 1).multiply(Functions.GRAY_DECODE.z(k + 1)));
  }
}
