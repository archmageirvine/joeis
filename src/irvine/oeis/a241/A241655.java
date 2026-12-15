package irvine.oeis.a241;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A241655
 * @author Gregory Morse
 */
public class A241655 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A241655() {
    super(0, false, p -> {
      final int[] counts = PartitionUtils.evenOddCounts(p);
      return 2L * counts[0] > counts[1];
    });
  }
}
