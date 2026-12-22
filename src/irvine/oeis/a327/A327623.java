package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A327623 Number of parts in all n-times partitions of n into distinct parts.
 * @author Gregory Morse
 */
public class A327623 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(true, NestedPartitions.Statistic.LEAVES);
    return n -> partitions.at(n, n);
  }

  /** Construct the sequence. */
  public A327623() {
    super(0, terms());
  }
}
