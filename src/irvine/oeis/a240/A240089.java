package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A240089 Number of partitions of n having integer root mean square.
 * @author Gregory Morse
 */
public class A240089 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A240089() {
    super(1, false, p -> {
      final long s = squares(p);
      return s % p.length == 0 && Z.valueOf(s / p.length).isSquare();
    });
  }
}
