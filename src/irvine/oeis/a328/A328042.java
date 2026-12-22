package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A328042 Number of parts in all proper twice partitions of n.
 * @author Gregory Morse
 */
public class A328042 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(false, NestedPartitions.Statistic.LEAVES);
    return n -> partitions.proper(n, 2);
  }

  /** Construct the sequence. */
  public A328042() {
    super(3, terms());
  }
}
