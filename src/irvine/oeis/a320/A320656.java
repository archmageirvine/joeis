package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A320656 Number of factorizations of n into squarefree semiprimes. Number of multiset partitions of the multiset of prime factors of n, into strict pairs.
 * @author Gregory Morse
 */
public class A320656 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A320656() {
    super(n -> Functions.OMEGA.i(n) == 2 && Predicates.SQUARE_FREE.is(n), false);
  }
}
