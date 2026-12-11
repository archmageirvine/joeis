package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327656 Maximum divisor of n that is 1 or whose prime indices have a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A327656 extends LambdaSequence {

  /** Construct the sequence. */
  public A327656() {
    super(1, n -> PrimeIndexDivisors.maximum(Z.valueOf(n), Rule.COMMON_DIVISOR));
  }
}
