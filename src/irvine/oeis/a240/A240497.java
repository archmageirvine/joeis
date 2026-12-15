package irvine.oeis.a240;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A240497
 * @author Gregory Morse
 */
public class A240497 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240497() {
    super(1, false, p -> {
      final long sum = (long) p[0] + PartitionUtils.min(p);
      return (sum & 1) == 0 && hasMultiplicity(p, sum / 2);
    });
  }
}
