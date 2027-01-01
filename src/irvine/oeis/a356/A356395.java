package irvine.oeis.a356;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a215.A215022;

/**
 * A356395 Nonnegative numbers k such that the negaFibonacci representation of k (A215022(k)) is palindromic.
 * @author Gregory Morse
 */
public class A356395 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A356395() {
    super(1, 0, new A215022(), n -> Predicates.PALINDROME.is(n));
  }
}
