package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;
import irvine.oeis.MultisetPartitions;

/**
 * A317826 Number of partitions of n with carry-free sum in factorial base.
 * @author Georg Fischer
 */
public class A317826 extends LambdaSequence {

  /** Construct the sequence. */
  public A317826() {
    // Each factorial-base digit supplies that many copies of one letter.
    super(0, n -> MultisetPartitions.unrestricted(ZUtils.factorialBaseList(Z.valueOf(n)).stream().mapToInt(Z::intValueExact).toArray()));
  }
}
