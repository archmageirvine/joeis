package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327657 Number of divisors of n that are 1 or whose prime indices have a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A327657 extends LambdaSequence {

  /** Construct the sequence. */
  public A327657() {
    super(1, n -> PrimeIndexDivisors.count(Z.valueOf(n), Rule.COMMON_DIVISOR, true));
  }
}
