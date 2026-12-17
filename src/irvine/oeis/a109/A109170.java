package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A109170 Continued fraction expansion of 2*x which equals the continued fraction of x (A109168) interleaved with positive even numbers.
 * @author Georg Fischer
 */
public class A109170 extends LambdaSequence {

  /** Construct the sequence. */
  public A109170() {
    super(1, n -> {
      if ((n & 1) != 0) {
        return Z.valueOf(n).add(1);
      }
      // Strip powers of two until the index is 2 modulo 4.
      final long scale = Long.lowestOneBit(n) / 2;
      return Z.valueOf(n / scale / 4 + 1).multiply(scale);
    });
  }
}
