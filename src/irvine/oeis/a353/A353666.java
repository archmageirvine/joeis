package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a351.A351546;

/**
 * A353666 a(n) = gcd(n, A351546(n)).
 * @author Gregory Morse
 */
public class A353666 extends LambdaSequence {

  static Z divisor(final Z n) {
    return n.gcd(A351546.coprimePart(n));
  }

  /** Construct the sequence. */
  public A353666() {
    super(1, n -> divisor(Z.valueOf(n)));
  }
}
