package irvine.oeis.a357;

import irvine.math.partition.EqualPrimeIndexWeight;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A357879 Number of divisors of n with the same sum of prime indices as their quotient. Central column of A321144, taking gaps as 0's.
 * @author Gregory Morse
 */
public class A357879 extends LambdaSequence {

  /** Construct the sequence. */
  public A357879() {
    super(1, n -> EqualPrimeIndexWeight.balancedDivisors(Z.valueOf(n)));
  }
}
