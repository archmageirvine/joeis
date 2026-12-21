package irvine.oeis.a226;

import java.util.HashMap;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A226387 Inverse permutation to A085612.
 * @author Gregory Morse
 */
public class A226387 extends Sequence1 {

  private final HashMap<Z, long[]> mRows = new HashMap<>();
  private long mRow = 0;
  private long mN = 0;

  @Override
  public Z next() {
    // Assign each integer to the next vacant position of its signature.
    // Only the first value that cannot be placed starts a new row.
    final long[] row = mRows.computeIfAbsent(FactorUtils.leastPrimeSignature(++mN), k -> new long[2]);
    if (row[1] == 0) {
      row[0] = mRow * (mRow + 1) / 2 + 1;
      row[1] = ++mRow;
    }
    --row[1];
    return Z.valueOf(row[0]++);
  }
}
