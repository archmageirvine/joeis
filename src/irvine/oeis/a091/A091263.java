package irvine.oeis.a091;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A091263 Inverse permutation to A091023.
 * @author Gregory Morse
 */
public class A091263 extends Sequence1 {

  private final A091068 mRanks = new A091068();
  private int[] mAssigned = new int[2];
  private int mPlaced = 0;

  @Override
  public Z next() {
    final int r = mRanks.next().intValueExact();
    // At most mPlaced indices below the desired unused index are occupied.
    while ((long) r + mPlaced + 1 >= mAssigned.length) {
      final int oldLength = mAssigned.length;
      mAssigned = Arrays.copyOf(mAssigned, Math.multiplyExact(oldLength, 2));
      mAssigned[oldLength] = mPlaced;
    }
    // Fenwick binary lifting: largest prefix with at most r unused indices.
    int prefix = 0;
    int occupied = 0;
    for (int step = mAssigned.length >>> 1; step != 0; step >>>= 1) {
      final int next = prefix + step;
      if (next - occupied - mAssigned[next] <= r) {
        occupied += mAssigned[next];
        prefix = next;
      }
    }
    final int k = prefix + 1;
    for (int j = k; j < mAssigned.length; j += j & -j) {
      ++mAssigned[j];
    }
    ++mPlaced;
    return Z.valueOf(k);
  }
}
