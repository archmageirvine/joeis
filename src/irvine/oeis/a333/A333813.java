package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.a000.A000244;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A333813 a(n) = 2^(1 + floor(n*log_2(3))) - (3^n + 1).
 * @author Gregory Morse
 */
public class A333813 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A333813() {
    super(0, (a, n) -> Z.ONE.shiftLeft(a.bitLength()).subtract(a).subtract(1), new A000244());
  }
}
