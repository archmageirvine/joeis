package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A337623 a(n) is the least positive multiple of 2*n-1 containing only the digits 0 and 1 in base n.
 * @author Gregory Morse
 */
public class A337623 extends LambdaSequence {

  /** Construct the sequence. */
  public A337623() {
    super(1, n -> {
      Z reversed = Z.ZERO;
      for (Z bits = Z.valueOf(n).multiply2().subtract(1); !bits.isZero(); bits = bits.shiftRight(1)) {
        reversed = reversed.multiply(n).add(bits.testBit(0) ? 1 : 0);
      }
      return reversed;
    });
  }
}
