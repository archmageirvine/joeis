package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A099898 Shifts left and divides by 4 under the XOR BINOMIAL transform (A099899).
 * @author Gregory Morse
 */
public class A099898 extends LambdaSequence {

  /** Construct the sequence. */
  public A099898() {
    super(0, n -> {
      if (n == 0) {
        return Z.ONE;
      }
      Z v = Z.ZERO;
      for (long k = 0; k < n; ++k) {
        final long j = k / 2;
        if ((j & (n - 1 - k + j)) == j) {
          v = v.setBit(Math.toIntExact(2 * (k + 1)));
        }
      }
      return v;
    });
  }
}
