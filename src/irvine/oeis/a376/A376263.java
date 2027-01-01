package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A376263 Number of strict integer compositions of n whose leaders of increasing runs are increasing.
 * @author Gregory Morse
 */
public class A376263 extends LambdaSequence {

  /** Construct the sequence. */
  public A376263() {
    super(0, new DistinctCompositionCounts().byLength(k -> k == 0 ? Z.ONE : Functions.BELL.z(k - 1)));
  }
}
