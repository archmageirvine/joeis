package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A356936 Number of multiset partitions of the multiset of prime indices of n into intervals. Number of factorizations of n into members of A073485.
 * @author Gregory Morse
 */
public class A356936 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A356936() {
    super(n -> Predicates.SQUARE_FREE.is(n)
        && Functions.PRIME_PI.l(Functions.GPF.z(n)) - Functions.PRIME_PI.l(Functions.LPF.z(n)) + 1 == Functions.OMEGA.l(n), false);
  }
}
