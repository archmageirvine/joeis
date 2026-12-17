package irvine.oeis.a332;

import irvine.oeis.PartitionRunStatistics;
import java.util.BitSet;

/**
 * A332576 Number of integer partitions of n that are all 1's or whose run-lengths cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A332576 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A332576() {
    super(0, true, p -> {
      final BitSet values = new BitSet();
      for (final int v : runs(p)) {
        values.set(v);
      }
      return p[0] == 1 || values.nextClearBit(1) == values.length();
    });
  }
}
