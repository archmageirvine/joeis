package irvine.oeis.a323;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A323093 Number of integer partitions of n where no part is 2^k times any other part, for any k &gt; 0.
 * @author Gregory Morse
 */
public class A323093 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A323093() {
    super(0, true, p -> {
      for (int i = 0; i < p.length; ++i) {
        for (int j = i + 1; j < p.length; ++j) {
          if (p[i] != p[j] && p[i] % p[j] == 0 && Integer.bitCount(p[i] / p[j]) == 1) {
            return false;
          }
        }
      }
      return true;
    });
  }
}
