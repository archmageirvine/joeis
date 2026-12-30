package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A178058 Number of 1's in the Gray code for binomial(n,m).
 * @author Gregory Morse
 */
public class A178058 extends LambdaTriangle {

  /** Construct the sequence. */
  public A178058() {
    super(0, 0, 0, (n, k) -> Z.valueOf(Functions.GRAY_ENCODE.z(Binomial.binomial(n, k)).bitCount()));
  }
}
