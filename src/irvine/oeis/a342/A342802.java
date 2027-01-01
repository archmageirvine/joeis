package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A342802 Replace 2^k with (-3)^k in binary expansion of n.
 * @author Gregory Morse
 */
public class A342802 extends LambdaSequence {

  /** Construct the sequence. */
  public A342802() {
    super(0, n -> {
      Z sum = Z.ZERO;
      for (long bit = Long.highestOneBit(n); bit != 0; bit >>>= 1) {
        sum = sum.multiply(-3).add((n & bit) == 0 ? 0 : 1);
      }
      return sum;
    });
  }
}
