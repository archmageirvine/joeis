package irvine.oeis.a318;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318979 Number of divisors of n with relatively prime prime indices, meaning they belong to A289509.
 * @author Gregory Morse
 */
public class A318979 extends LambdaSequence {

  /** Construct the sequence. */
  public A318979() {
    super(1, n -> PrimeIndexDivisors.count(Z.valueOf(n), Rule.RELATIVELY_PRIME, false));
  }
}
