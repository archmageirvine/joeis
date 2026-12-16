package irvine.oeis.a238;

import java.util.Arrays;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A238628 Number of partitions p of n such that n - max(p) is a part of p.
 * @author Gregory Morse
 */
public class A238628 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A238628() {
    super(1, false, p -> PartitionUtils.isPart(p, Arrays.stream(p).sum() - p[0]));
  }
}
