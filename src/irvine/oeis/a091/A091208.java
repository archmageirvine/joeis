package irvine.oeis.a091;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a014.A014580;

/**
 * A091208 A014580-indices of irreducible GF(2)[X]-polynomials that are also primes.
 * @author Gregory Morse
 */
public class A091208 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A091208() {
    super(1, 1, new A014580(), Predicates.PRIME::is);
  }
}
