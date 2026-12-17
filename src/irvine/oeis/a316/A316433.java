package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A316433 Number of integer partitions of n whose length is equal to the LCM of all parts.
 * @author Gregory Morse
 */
public class A316433 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A316433() {
    super(1, false, p -> {
      long lcm = 1;
      for (final int v : p) {
        if (p.length % v != 0) {
          return false;
        }
        lcm = Functions.LCM.l(lcm, v);
      }
      return lcm == p.length;
    });
  }
}
