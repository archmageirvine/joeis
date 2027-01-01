package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A104258 Replace 2^i with n^i in binary representation of n.
 * @author Gregory Morse
 */
public class A104258 extends LambdaSequence {

  /** Construct the sequence. */
  public A104258() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (long bit = Long.highestOneBit(n); bit != 0; bit >>>= 1) {
        sum = sum.multiply(n).add((n & bit) == 0 ? 0 : 1);
      }
      return sum;
    });
  }
}
