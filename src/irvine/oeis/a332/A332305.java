package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A332305 Number of compositions (ordered partitions) of n into distinct parts such that number of parts is even.
 * @author Gregory Morse
 */
public class A332305 extends LambdaSequence {

  /** Construct the sequence. */
  public A332305() {
    super(0, new DistinctCompositionCounts().byLength(k -> (k & 1) == 0 ? Functions.FACTORIAL.z(k) : Z.ZERO));
  }
}
