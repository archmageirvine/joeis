package irvine.oeis.a299;

import java.util.ArrayList;
import java.util.List;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a050.A050376;

/**
 * A299759 Triangle read by rows in which row n lists in order all FDH numbers of strict integer partitions of n.
 * @author Gregory Morse
 */
public class A299759 extends Sequence1 {

  private final A050376 mPrimes = new A050376();
  private final List<Z> mFactors = new ArrayList<>();
  private final List<Z> mRow = new ArrayList<>(List.of(Z.ONE));
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mRow.size()) {
      mFactors.add(mPrimes.next());
      mRow.clear();
      final DistinctPartsPartition parts = new DistinctPartsPartition(mFactors.size());
      int[] p;
      while ((p = parts.next()) != null) {
        Z product = Z.ONE;
        for (final int part : p) {
          product = product.multiply(mFactors.get(part - 1));
        }
        mRow.add(product);
      }
      mRow.sort(null);
      mK = 0;
    }
    return mRow.get(mK++);
  }
}
