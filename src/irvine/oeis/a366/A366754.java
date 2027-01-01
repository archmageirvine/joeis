package irvine.oeis.a366;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a304.A304796;

/**
 * A366754 Number of non-knapsack integer partitions of n.
 * @author Gregory Morse
 */
public class A366754 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return IntegerPartition.count(++mN, p -> {
      for (final int w : A304796.counts(p, mN)) {
        if (w > 1) {
          return true;
        }
      }
      return false;
    });
  }
}
