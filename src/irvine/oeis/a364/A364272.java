package irvine.oeis.a364;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364272 Number of strict integer partitions of n containing the sum of some subset of the parts. A variation of sum-full strict partitions.
 * @author Gregory Morse
 */
public class A364272 extends LambdaSequence {

  static boolean containsSum(final int[] p) {
    Z sums = Z.ONE;
    for (int j = p.length - 1; j >= 0; --j) {
      if (sums.testBit(p[j])) {
        return true;
      }
      sums = sums.or(sums.shiftLeft(p[j]));
    }
    return false;
  }

  /** Construct the sequence. */
  public A364272() {
    super(0, n -> n == 0 ? Z.ZERO : DistinctPartsPartition.count(Math.toIntExact(n), A364272::containsSum));
  }
}
