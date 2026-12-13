package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325594 Last remaining numbers after a symmetric variation of the Josephus problem.
 * @author Gregory Morse
 */
public class A325594 extends LambdaSequence {

  /** Construct the sequence. */
  public A325594() {
    super(1, n -> Z.valueOf(survivor(n)));
  }

  /**
   * Return the survivor of the clockwise and counterclockwise removal process.
   * @param n number of people
   * @return the survivor
   */
  public static long survivor(final long n) {
    if (n <= 3) {
      return n == 2 ? 1 : n;
    }
    final long q = n / 8;
    final int r = (int) (n % 8);
    final long j = survivor(2 * q + (r >= 4 ? 1 : 0));
    switch (r) {
      case 0:
        return 4 * j - 1 - j / (q + 1);
      case 1:
        return n + 4 - 4 * j;
      case 2:
        return 4 * j - 3 - j / (q + 2);
      case 3:
        return n + 4 - 4 * j;
      case 4:
      case 6:
        return n + 4 - 4 * j + j / (q + 2);
      case 5:
        return 4 * j - 1;
      default:
        return 4 * j - 3;
    }
  }
}
