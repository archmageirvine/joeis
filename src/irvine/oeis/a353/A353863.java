package irvine.oeis.a353;

import irvine.oeis.PartitionRunStatistics;
import java.util.BitSet;

/**
 * A353863 Number of integer partitions of n whose weak run-sums cover an initial interval of nonnegative integers.
 * @author Gregory Morse
 */
public class A353863 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A353863() {
    super(0, true, p -> {
      final BitSet values = new BitSet();
      int s = 0;
      for (int k = 0; k < p.length; ++k) {
        s = k > 0 && p[k] == p[k - 1] ? s + p[k] : p[k];
        values.set(s);
      }
      return values.nextClearBit(1) == values.length();
    });
  }
}
