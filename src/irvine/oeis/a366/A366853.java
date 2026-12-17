package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A366853 Number of integer partitions of n into odd, pairwise coprime parts.
 * @author Gregory Morse
 */
public class A366853 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A366853() {
    super(0, true, p -> {
      for (int k = 0; k < p.length; ++k) {
        if ((p[k] & 1) == 0) {
          return false;
        }
        for (int j = 0; j < k; ++j) {
          if (Functions.GCD.l(p[j], p[k]) != 1) {
            return false;
          }
        }
      }
      return true;
    });
  }
}
