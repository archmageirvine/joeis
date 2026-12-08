package irvine.oeis.a102;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A102623 Number of compositions into a prime number of distinct parts.
 * @author Gregory Morse
 */
public class A102623 extends LambdaSequence {

  /** Construct the sequence. */
  public A102623() {
    super(1, new DistinctCompositionCounts().byLength(k -> new Fast().isPrime(k) ? Functions.FACTORIAL.z(k) : Z.ZERO));
  }
}
