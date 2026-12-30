package irvine.oeis.a403;

import java.util.BitSet;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403229 Number of partitions of n such that the sum of the distinct parts equals the sum of the distinct multiplicities.
 * @author Gregory Morse
 */
public class A403229 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final BitSet seen = new BitSet();
    return IntegerPartition.count(++mN, p -> {
      int sum = 0;
      for (int k = 0; k < p.length; ++k) {
        if (k == 0 || p[k] != p[k - 1]) {
          sum += p[k];
        }
      }
      return sum == A403228.sumOfDistinctMultiplicities(p, seen);
    });
  }
}
