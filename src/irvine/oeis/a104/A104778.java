package irvine.oeis.a104;

import java.util.TreeSet;

import irvine.math.Comparators;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.Kostka;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A104778 Table of values with shape sequence A000041 related to involutions and multinomials. Also column sums of the Kostka matrices associated with the partitions (in Abramowitz &amp; Stegun ordering).
 * @author Gregory Morse
 */
public class A104778 extends Sequence0 {

  private final Kostka mKostka = new Kostka();
  private final TreeSet<int[]> mParts = new TreeSet<>(Comparators.ABRAHAM_STEGUN);
  private int mN = -1;

  @Override
  public Z next() {
    if (mParts.isEmpty()) {
      final IntegerPartition ip = new IntegerPartition(++mN);
      int[] p;
      while ((p = ip.next()) != null) {
        mParts.add(p);
      }
    }
    return mKostka.columnSum(mParts.pollFirst());
  }
}
