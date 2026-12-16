package irvine.oeis.a241;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A241655 Number of partitions p of n such that 2*(number of even numbers in p) &gt; (number of odd numbers in p).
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
