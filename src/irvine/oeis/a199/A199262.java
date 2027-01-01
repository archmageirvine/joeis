package irvine.oeis.a199;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A199262 Smallest m such that A199238(m) = n.
 * @author Gregory Morse
 */
public class A199262 extends LambdaSequence {

  /** Construct the sequence. */
  public A199262() {
    super(0, n -> {
      // The weight must exceed the remainder. Search by bit length.
      for (long len = n + 1; ; ++len) {
        final Z top = Z.ONE.shiftLeft(len - 1);
        Z best = top.multiply2();
        for (long weight = n + 1; weight <= len; ++weight) {
          Z k = top.add(Z.ONE.shiftLeft(weight - 1)).subtract(1);
          while (k.compareTo(best) < 0) {
            if (k.mod(weight) == n) {
              best = k;
              break;
            }
            k = Functions.SWIZZLE.z(k);
          }
        }
        if (best.bitLength() == len) {
          return best;
        }
      }
    });
  }
}
