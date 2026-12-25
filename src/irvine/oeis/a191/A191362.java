package irvine.oeis.a191;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A191362 Number of the diagonal of the dispersion of the even positive integers that contains n.
 * @author Gregory Morse
 */
public class A191362 extends LambdaSequence {

  /** Construct the sequence. */
  public A191362() {
    super(1, n -> {
      final Z value = Z.valueOf(n);
      final int shift = value.getLowestSetBit();
      return value.shiftRight(shift + 1).subtract(shift);
    });
  }
}
