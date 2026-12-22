package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.a007.A007954;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A376257 a(n) = (n - c(n))*(-1)^c(n), where c(n) is the product of the digits of n (A007954).
 * @author Gregory Morse
 */
public class A376257 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A376257() {
    super(1, new A007954().skip(1), (n, v) -> Z.valueOf(n).subtract(v).multiply(Z.valueOf(-1).pow(v)));
  }
}
