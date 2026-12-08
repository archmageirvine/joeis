package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A339175 Number of compositions (ordered partitions) of n into distinct parts such that the average of the parts is an integer.
 * is an integer.
 * @author Gregory Morse
 */
public class A339175 extends LambdaSequence {

  /** Construct the sequence. */
  public A339175() {
    super(1, new DistinctCompositionCounts().weighted((n, k) -> k != 0 && n % k == 0 ? Functions.FACTORIAL.z(k) : Z.ZERO));
  }
}
