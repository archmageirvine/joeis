package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A327553 Number of partitions in all twice partitions of n where both partitions are strict.
 * @author Gregory Morse
 */
public class A327553 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(true, true, NestedPartitions.Statistic.IMMEDIATE);
    return n -> partitions.at(n, 2);
  }

  /** Construct the sequence. */
  public A327553() {
    super(0, terms());
  }
}
