package irvine.oeis.a356;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a215.A215023;

/**
 * A356396 Nonnegative numbers k such that the negaFibonacci representation of -k (A215023(k)) is palindromic.
 * @author Gregory Morse
 */
public class A356396 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A356396() {
    super(1, 0, new A215023(), n -> Predicates.PALINDROME.is(n));
  }
}
