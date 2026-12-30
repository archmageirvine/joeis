package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a351.A351568;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A402598 a(n) = 1 if n is a multiple of A351568(n), otherwise 0, where A351568(n) is sum of the divisors of the largest unitary divisor of n that is a square.
 * @author Gregory Morse
 */
public class A402598 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A402598() {
    super(1, (t, n) -> Z.valueOf(n).mod(t).isZero() ? Z.ONE : Z.ZERO, new A351568());
  }
}
