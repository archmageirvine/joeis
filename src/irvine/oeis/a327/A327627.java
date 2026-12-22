package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A327627 Number of parts in all thrice partitions of n.
 * @author Gregory Morse
 */
public class A327627 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(false, NestedPartitions.Statistic.LEAVES);
    return n -> partitions.at(n, 3);
  }

  /** Construct the sequence. */
  public A327627() {
    super(0, terms());
  }
}
