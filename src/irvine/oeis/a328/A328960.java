package irvine.oeis.a328;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A328960 Number of integer partitions of n whose number of nontrivial submultisets is greater than their number of distinct parts times their number of parts minus 1.
 * @author Gregory Morse
 */
public class A328960 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return IntegerPartition.count(++mN, p -> {
      Z subsets = Z.ONE;
      int distinct = 0;
      for (int i = 0; i < p.length; ) {
        final int start = i++;
        while (i < p.length && p[i] == p[start]) {
          ++i;
        }
        subsets = subsets.multiply(i - start + 1);
        ++distinct;
      }
      return subsets.compareTo(2L + (long) distinct * (p.length - 1)) > 0;
    });
  }
}
