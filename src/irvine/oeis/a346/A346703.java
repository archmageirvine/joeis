package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346703 Product of primes at odd positions in the weakly increasing list (with multiplicity) of prime factors of n.
 * n.
 * @author Gregory Morse
 */
public class A346703 extends LambdaSequence {

  /** Construct the sequence. */
  public A346703() {
    super(1, n -> PartitionBisection.product(Z.valueOf(n), true, false));
  }
}
