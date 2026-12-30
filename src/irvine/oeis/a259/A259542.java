package irvine.oeis.a259;

import irvine.math.predicate.Predicates;

/**
 * A259542 a(1) = 1, for n &gt; 1 a(n) = smallest number not already in the sequence such that the arithmetic mean of two neighboring terms is a triangular number.
 * @author Gregory Morse
 */
public class A259542 extends A259260 {

  /** Construct the sequence. */
  public A259542() {
    super(5, Predicates.TRIANGULAR::is);
  }
}
