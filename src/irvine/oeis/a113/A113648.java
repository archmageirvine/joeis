package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A113648 A variant of Josephus Problem in which 2 persons are to be eliminated at the same time.
 * @author Gregory Morse
 */
public class A113648 extends LambdaSequence {

  /** Construct the sequence. */
  public A113648() {
    super(1, n -> Z.valueOf(survivor(n)));
  }

  private static long survivor(final long n) {
    if (n == 1) {
      return 1;
    }
    final long m = n / 2;
    if ((n & 1) == 0) {
      final long r = survivor(m);
      return r > m ? 2 * r - 2 * m - 1 : 2 * r + 2 * m - 1;
    }
    final long r = survivor(m + 1);
    if (r == 1) {
      return 2 * m + 1;
    }
    return r >= m + 3 ? 2 * r - 2 * m - 5 : 2 * r + 2 * m - 2;
  }
}
