package irvine.oeis.a363;

import irvine.math.partition.DistinctPartsPartition;
import irvine.oeis.LambdaSequence;

/**
 * A363528 Number of strict integer partitions of n with weighted sum divisible by reverse-weighted sum.
 * @author Gregory Morse
 */
public class A363528 extends LambdaSequence {

  /** Construct the sequence. */
  public A363528() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> {
      long forward = 0;
      long reverse = 0;
      for (int j = 0; j < p.length; ++j) {
        forward += (long) p[j] * (p.length - j);
        reverse += (long) p[j] * (j + 1);
      }
      return forward % reverse == 0;
    }));
  }
}
