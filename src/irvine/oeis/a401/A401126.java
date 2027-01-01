package irvine.oeis.a401;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A401126 a(n) is the integer written at position n by the following process: Start at position zero; with each iteration, first move left by the largest unused positive even integer that leads to an unoccupied nonnegative position, writing that even integer at the original position before moving; if no such move exists, remain in place. Then move right by the smallest unused positive odd integer that leads to an unoccupied position, writing that integer at the original position before moving.
 * @author Sean A. Irvine
 */
public class A401126 extends Sequence0 {

  private final Map<Long, Long> mOccupied = new HashMap<>();
  private final Set<Long> mUsed = new HashSet<>();
  private long mPos;
  private long mPrefix;
  private long mN = 0;

  /** Construct the sequence. */
  public A401126() {
    mOccupied.put(0L, 1L);
    mUsed.add(1L);
    mPos = 1;
    mPrefix = 1;
  }

  @Override
  public Z next() {
    while (!mOccupied.containsKey(mN)) {
      // Move left by the largest unused positive even integer
      // leading to an unoccupied nonnegative position.
      for (long dest = mPos & 1; dest <= mPos - 2; dest += 2) {
        final long x = mPos - dest;
        if (!mOccupied.containsKey(dest) && !mUsed.contains(x)) {
          mOccupied.put(mPos, x);
          mUsed.add(x);
          mPos = dest;
          break;
        }
      }

      // Move right by the smallest unused positive odd integer
      // leading to an unoccupied position.
      long x = 1;
      while (mUsed.contains(x) || mOccupied.containsKey(mPos + x)) {
        x += 2;
      }
      mOccupied.put(mPos, x);
      mUsed.add(x);
      mPos += x;
      while (mOccupied.containsKey(mPrefix)) {
        ++mPrefix;
      }
    }
    return Z.valueOf(mOccupied.get(mN++));
  }
}
