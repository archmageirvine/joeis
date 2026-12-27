package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088864 Maximum of the products of left and right parts when splitting the binary representation of n.
 * @author Gregory Morse
 */
public class A088864 extends LambdaSequence {

  /** Construct the sequence. */
  public A088864() {
    super(1, n -> {
      long best = 0;
      for (long place = 2; place > 0 && place <= n; place <<= 1) {
        best = Math.max(best, n / place * (n & (place - 1)));
      }
      return Z.valueOf(best);
    });
  }
}
