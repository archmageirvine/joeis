package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A327646 Total number of steps in all proper many times partitions of n.
 * @author Gregory Morse
 */
public class A327646 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(false, NestedPartitions.Statistic.COUNT);
    return n -> partitions.sumProper(n, true);
  }

  /** Construct the sequence. */
  public A327646() {
    super(0, terms());
  }
}
