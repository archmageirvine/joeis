package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.NestedPartitions;
import java.util.function.Function;

/**
 * A328041 Number of parts in all proper floor(n/2)-times partitions of n.
 * @author Gregory Morse
 */
public class A328041 extends LambdaSequence {

  private static Function<Long, Z> terms() {
    final NestedPartitions partitions = new NestedPartitions(false, NestedPartitions.Statistic.LEAVES);
    return n -> partitions.proper(n, n / 2);
  }

  /** Construct the sequence. */
  public A328041() {
    super(0, terms());
  }
}
