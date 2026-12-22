package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A327554 Number of partitions in all twice partitions of n where the second partition is strict.
 * @author Gregory Morse
 */
public class A327554 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(false, true, NestedPartitions.Statistic.IMMEDIATE);
    return n -> partitions.at(n, 2);
  }

  /** Construct the sequence. */
  public A327554() {
    super(0, terms());
  }
}
