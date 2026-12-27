package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A374176 a(n) is the maximum number of consecutive bit changes in the binary representation of n.
 * @author Gregory Morse
 */
public class A374176 extends LambdaSequence {

  /** Construct the sequence. */
  public A374176() {
    super(1, A374176::changes);
  }

  /**
   * Longest run of adjacent bit changes.
   * @param n positive number
   * @return maximum number of changes
   */
  public static Z changes(final long n) {
    long v = (n ^ (n >>> 1)) & (Long.highestOneBit(n) - 1);
    int count = 0;
    while (v != 0) {
      v &= v >>> 1;
      ++count;
    }
    return Z.valueOf(count);
  }
}
