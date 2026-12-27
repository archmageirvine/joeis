package irvine.oeis.a321;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A321452 Number of integer partitions of n that can be partitioned into two or more blocks with equal sums.
 * @author Gregory Morse
 */
public class A321452 extends Sequence0 {

  private int mN = -1;

  private static boolean pack(final int[] parts, final int k, final int[] room, final int start) {
    if (k == parts.length || parts[k] == 1) {
      return true;
    }
    for (int i = start; i < room.length; ++i) {
      if (room[i] >= parts[k] && (i == start || room[i] != room[i - 1])) {
        room[i] -= parts[k];
        if (pack(parts, k + 1, room, k + 1 < parts.length && parts[k] == parts[k + 1] ? i : 0)) {
          return true;
        }
        room[i] += parts[k];
      }
    }
    return false;
  }

  @Override
  public Z next() {
    if (++mN < 2) {
      return Z.ZERO;
    }
    // A solution with a composite number of blocks can be merged to one
    // with a prime number of blocks.
    final Z[] primes = Jaguar.factor(mN).toZArray();
    return IntegerPartition.count(mN, p -> {
      for (final Z q : primes) {
        final int blocks = q.intValueExact();
        final int target = mN / blocks;
        if (p[0] <= target) {
          final int[] room = new int[blocks];
          Arrays.fill(room, target);
          if (pack(p, 0, room, 0)) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
