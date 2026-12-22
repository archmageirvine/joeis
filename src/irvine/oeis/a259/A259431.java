package irvine.oeis.a259;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A259431 Inverse of permutation in A183209.
 * @author Gregory Morse
 */
public class A259431 extends LambdaSequence {

  private static Z inverse(Z n) {
    Z scale = Z.ONE;
    Z shift = Z.ZERO;
    while (!Z.ONE.equals(n)) {
      final Z[] qr = n.divideAndRemainder(Z.THREE);
      if (Z.TWO.equals(qr[1])) {
        // Even position: n = 3 * parent - 1.
        n = qr[0].add(1);
      } else {
        // Odd position: n = floor(3 * parent / 2).
        n = qr[0].multiply2().add(qr[1]);
        shift = shift.add(scale);
      }
      scale = scale.multiply2();
    }
    return scale.subtract(shift);
  }

  /** Construct the sequence. */
  public A259431() {
    super(1, n -> inverse(Z.valueOf(n)));
  }
}
