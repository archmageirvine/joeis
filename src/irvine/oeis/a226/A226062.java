package irvine.oeis.a226;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A226062 a(n) = Bulgarian solitaire operation applied to the partition encoded in the runlengths of binary expansion of n.
 * @author Gregory Morse
 */
public class A226062 extends Sequence0 {

  private long mN = -1;

  /**
   * Decode the binary runs, from the least significant end, as an ascending partition.
   * @param n partition code
   * @return parts
   */
  public static int[] partition(final Z n) {
    final int[] parts = new int[n.bitLength()];
    int count = 0;
    int size = 1;
    for (int k = 1; k <= parts.length; ++k) {
      if (n.testBit(k) == n.testBit(k - 1)) {
        ++size;
      } else {
        parts[count++] = size;
      }
    }
    return Arrays.copyOf(parts, count);
  }

  /**
   * Perform one Bulgarian solitaire move.
   * @param n partition code
   * @return code of the next partition
   */
  public static Z step(final Z n) {
    final int[] parts = partition(n);
    if (parts.length == 0) {
      return Z.ZERO;
    }
    final int[] next = new int[parts.length + 1];
    next[0] = parts.length;
    for (int k = 0; k < parts.length; ++k) {
      next[k + 1] = parts[k] - 1;
    }
    Arrays.sort(next);
    Z res = Z.ZERO;
    boolean ones = true;
    for (int k = next.length - 1; k >= 0 && next[k] > 0; --k) {
      final int len = next[k] - (k == 0 || next[k - 1] == 0 ? 1 : next[k - 1]) + 1;
      res = ones ? res.add(1).shiftLeft(len).subtract(1) : res.shiftLeft(len);
      ones = !ones;
    }
    return res;
  }

  @Override
  public Z next() {
    return step(Z.valueOf(++mN));
  }
}
