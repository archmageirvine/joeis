package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a371.CollatzBinaryExpansion;

/**
 * A372352 The difference between n and the largest term of A086893 &lt;= n.
 * @author Gregory Morse
 */
public class A372352 extends LambdaSequence {

  /** Construct the sequence. */
  public A372352() {
    super(1, k -> difference(Z.valueOf(k)));
  }

  private static Z difference(final Z n) {
    final int bits = n.bitLength();
    final Z s = CollatzBinaryExpansion.stern(bits);
    return n.subtract(s.compareTo(n) <= 0 ? s : CollatzBinaryExpansion.stern(bits - 1));
  }
}
