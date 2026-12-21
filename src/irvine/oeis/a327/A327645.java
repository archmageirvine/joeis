package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A327645 Number of proper n-times partitions of 2n.
 * @author Gregory Morse
 */
public class A327645 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(false, NestedPartitions.Statistic.COUNT);
    return n -> partitions.proper(Math.multiplyExact(2, n), n);
  }

  /** Construct the sequence. */
  public A327645() {
    super(0, terms());
  }
}
