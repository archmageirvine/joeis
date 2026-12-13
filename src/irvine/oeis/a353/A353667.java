package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A353667 a(n) = n / gcd(n, A351546(n)).
 * @author Gregory Morse
 */
public class A353667 extends LambdaSequence {

  private static Z complement(final Z n) {
    return n.divide(A353666.divisor(n));
  }

  /** Construct the sequence. */
  public A353667() {
    super(1, n -> complement(Z.valueOf(n)));
  }
}
