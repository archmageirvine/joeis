package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A327648 Number of parts in all proper many times partitions of n.
 * @author Gregory Morse
 */
public class A327648 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(false, NestedPartitions.Statistic.LEAVES);
    return n -> partitions.sumProper(n, false);
  }

  /** Construct the sequence. */
  public A327648() {
    super(0, terms());
  }
}
