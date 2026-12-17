package irvine.oeis.a325;

import irvine.oeis.PartitionStatisticsSequence;
import java.util.BitSet;

/**
 * A325768 Number of integer partitions of n for which every restriction to a subinterval has a different sum.
 * @author Gregory Morse
 */
public class A325768 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A325768() {
    super(0, true, p -> {
      final BitSet seen = new BitSet();
      for (int i = 0; i < p.length; ++i) {
        int sum = 0;
        for (int j = i; j < p.length; ++j) {
          sum += p[j];
          if (seen.get(sum)) {
            return false;
          }
          seen.set(sum);
        }
      }
      return true;
    });
  }
}
