package irvine.oeis.a119;

import irvine.factor.util.DivisorSubsetSums;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A119347 Number of distinct sums of distinct divisors of n. Here 0 (as the sum of an empty subset) is excluded from the count.
 * from the count.
 * @author Gregory Morse
 */
public class A119347 extends LambdaSequence {

  /** Construct the sequence. */
  public A119347() {
    super(1, n -> DivisorSubsetSums.count(Z.valueOf(n)));
  }
}
