package irvine.oeis.a366;

import irvine.oeis.PartitionStatisticsSequence;
import java.util.BitSet;

/**
 * A366753 Number of integer partitions of n without all different sums of two-element submultisets.
 * @author Gregory Morse
 */
public class A366753 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A366753() {
    super(0, false, p -> {
      final BitSet seen = new BitSet();
      for (int i = 0; i < p.length; ++i) {
        if (i == 0 || p[i - 1] != p[i]) {
          for (int j = i + 1; j < p.length; ++j) {
            if (j == i + 1 || p[j] != p[j - 1]) {
              final int s = p[i] + p[j];
              if (seen.get(s)) {
                return true;
              }
              seen.set(s);
            }
          }
        }
      }
      return false;
    });
  }
}
