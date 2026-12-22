package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A327769 Number of proper twice partitions of n.
 * @author Gregory Morse
 */
public class A327769 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(false, NestedPartitions.Statistic.COUNT);
    return n -> partitions.proper(n, 2);
  }

  /** Construct the sequence. */
  public A327769() {
    super(0, terms());
  }
}
