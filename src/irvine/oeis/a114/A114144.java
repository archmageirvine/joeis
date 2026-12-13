package irvine.oeis.a114;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A114144 A variant of the Josephus Problem in which three persons are to be eliminated at the same time.
 * @author Gregory Morse
 */
public class A114144 extends LambdaSequence {

  /** Construct the sequence. */
  public A114144() {
    super(1, n -> Z.valueOf(survivor(n)));
  }

  private static long survivor(final long n) {
    if (n == 1) {
      return 3;
    }
    final long m = n / 2;
    if ((n & 1) == 0) {
      final long r = survivor(m);
      return r > 2 * m ? 2 * r - 4 * m - 1 : 2 * r + 2 * m - 1;
    }
    final long r = survivor(m);
    if (r <= m) {
      return 2 * r + 2 * m + 2;
    }
    return r <= 2 * m ? 2 * r + 2 * m + 3 : 2 * r - 4 * m + 1;
  }
}
