package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A327594 Number of parts in all twice partitions of n.
 * @author Gregory Morse
 */
public class A327594 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(false, false, NestedPartitions.Statistic.LEAVES);
    return n -> partitions.at(n, 2);
  }

  /** Construct the sequence. */
  public A327594() {
    super(0, terms());
  }
}
