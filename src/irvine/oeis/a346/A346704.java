package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346704 Product of primes at even positions in the weakly increasing list (with multiplicity) of prime factors of n.
 * n.
 * @author Gregory Morse
 */
public class A346704 extends LambdaSequence {

  /** Construct the sequence. */
  public A346704() {
    super(1, n -> PartitionBisection.product(Z.valueOf(n), false, false));
  }
}
