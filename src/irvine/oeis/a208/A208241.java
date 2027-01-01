package irvine.oeis.a208;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A208241 Smallest prime greater than n, with n as prefix in binary representation.
 * @author Gregory Morse
 */
public class A208241 extends LambdaSequence {

  /** Construct the sequence. */
  public A208241() {
    super(1, n -> {
      for (long k = 1; ; ++k) {
        final Z start = Z.valueOf(n).shiftLeft(k);
        final Z p = Functions.NEXT_PRIME.z(start.subtract(1));
        if (p.shiftRight(k).equals(Z.valueOf(n))) {
          return p;
        }
      }
    });
  }
}
