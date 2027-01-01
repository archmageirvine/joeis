package irvine.oeis.a319;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A319318 Number of integer partitions of n such that every distinct submultiset has a different GCD.
 * @author Gregory Morse
 */
public class A319318 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return DistinctPartsPartition.count(++mN, p -> {
      // If two subsets agree, an element in their difference can also
      // be deleted from the whole set without changing its gcd.
      if (p.length > 1) {
        for (final int k : p) {
          Z v = Z.ZERO;
          for (final int j : p) {
            if (j != k) {
              v = v.gcd(Z.valueOf(j));
            }
          }
          if (v.gcd(Z.valueOf(k)).equals(v)) {
            return false;
          }
        }
      }
      return true;
    });
  }
}
