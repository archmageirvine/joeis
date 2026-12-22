package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A327552 Number of partitions in all twice partitions of n where the first partition is strict.
 * @author Gregory Morse
 */
public class A327552 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(true, false, NestedPartitions.Statistic.IMMEDIATE);
    return n -> partitions.at(n, 2);
  }

  /** Construct the sequence. */
  public A327552() {
    super(0, terms());
  }
}
