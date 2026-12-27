package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A123337 Number of ordered ways to write n as the sum of 5 squares less than 5^2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A123337 extends FiniteSequence {

  /** Construct the sequence. */
  public A123337() {
    super(0, FINITE, new Z[0]);
    final long[] ways = new long[5 * 16 + 1];
    ways[0] = 1;
    for (int k = 1; k <= 5; ++k) {
      for (int n = k * 16; n > 0; --n) {
        for (int j = 1; j < 5 && j * j <= n; ++j) {
          ways[n] += ways[n - j * j];
        }
      }
    }
    for (final long count : ways) {
      add(Z.valueOf(count));
    }
  }
}
