package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327296 a(n) is the decimal value of the largest binary palindrome that can be obtained from the digits of the binary representation of n.
 * @author Gregory Morse
 */
public class A327296 extends LambdaSequence {

  /** Construct the sequence. */
  public A327296() {
    super(0, n -> {
      final int ones = Long.bitCount(n);
      if (ones < 2) {
        return Z.valueOf(ones);
      }
      final int zeros = Long.SIZE - Long.numberOfLeadingZeros(n) - ones;
      final Z side = Z.ONE.shiftLeft(ones / 2).subtract(1);
      if ((ones & 1) == 0) {
        return side.shiftLeft(zeros + ones / 2).add(side);
      }
      final int half = (zeros + ones) / 2 - (zeros & 1);
      return side.shiftLeft(2 * half + 1 - ones / 2).add(Z.ONE.shiftLeft(half)).add(side);
    });
  }
}
