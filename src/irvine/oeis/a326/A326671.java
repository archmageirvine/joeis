package irvine.oeis.a326;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A326671 Number of factorizations of 2^n into factors &gt; 1 with even integer average.
 * @author Gregory Morse
 */
public class A326671 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    final int[][] residue = new int[mN + 1][mN + 1];
    for (int k = 1; k <= mN; ++k) {
      int t = 1 % k;
      for (int s = 1; s <= mN; ++s) {
        residue[k][s] = t;
        t = (int) (2L * t % k);
      }
    }
    // Divide each power of two by two before checking divisibility by the length.
    final IntegerPartition partitions = new IntegerPartition(mN);
    Z total = Z.ZERO;
    int[] parts;
    while ((parts = partitions.next()) != null) {
      long sum = 0;
      final int[] row = residue[parts.length];
      for (final int s : parts) {
        sum += row[s];
      }
      if (sum % parts.length == 0) {
        total = total.add(1);
      }
    }
    return total;
  }
}
