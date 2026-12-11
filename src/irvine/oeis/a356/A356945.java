package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A356945 Number of multiset partitions of the prime indices of n such that each block covers an initial interval. Number of factorizations of n into members of A055932.
 * @author Gregory Morse
 */
public class A356945 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A356945() {
    super(n -> Functions.PRIME_PI.l(Functions.GPF.z(n)) == Functions.OMEGA.l(n), false);
  }
}
