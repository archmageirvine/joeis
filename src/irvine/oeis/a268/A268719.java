package irvine.oeis.a268;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A268719 Triangular table T(n&gt;=0,k=0..n) = A003188(A006068(n) + A006068(k)), read by rows as A(0,0), A(1,0), A(1,1), A(2,0), A(2,1), A(2,2), ...
 * @author Gregory Morse
 */
public class A268719 extends LambdaTriangle {

  /** Construct the sequence. */
  public A268719() {
    super(0, 0, 0, (n, k) -> Functions.GRAY_ENCODE.z(Functions.GRAY_DECODE.z(n).add(Functions.GRAY_DECODE.z(k))));
  }
}
