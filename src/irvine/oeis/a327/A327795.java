package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A327795 Number of parts in all proper twice partitions of n into distinct parts.
 * @author Gregory Morse
 */
public class A327795 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(true, NestedPartitions.Statistic.LEAVES);
    return n -> partitions.proper(n, 2);
  }

  /** Construct the sequence. */
  public A327795() {
    super(1, terms());
  }
}
