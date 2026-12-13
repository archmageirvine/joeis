package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a351.A351546;

/**
 * A353668 a(n) = A351546(n) / gcd(n, A351546(n)).
 * @author Gregory Morse
 */
public class A353668 extends LambdaSequence {

  private static Z complement(final Z n) {
    final Z d = A351546.coprimePart(n);
    return d.divide(n.gcd(d));
  }

  /** Construct the sequence. */
  public A353668() {
    super(1, n -> complement(Z.valueOf(n)));
  }
}
