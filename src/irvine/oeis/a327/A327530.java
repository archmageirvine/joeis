package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327530 Number of divisors of n that are 1 or whose prime indices are relatively prime.
 * @author Gregory Morse
 */
public class A327530 extends LambdaSequence {

  /** Construct the sequence. */
  public A327530() {
    super(1, n -> PrimeIndexDivisors.count(Z.valueOf(n), Rule.RELATIVELY_PRIME, true));
  }
}
