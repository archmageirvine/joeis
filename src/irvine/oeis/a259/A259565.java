package irvine.oeis.a259;

import irvine.math.predicate.Predicates;

/**
 * A259565 a(1) = 1, for n &gt; 1 a(n) = smallest number not already in the sequence such that the arithmetic mean of two neighboring terms is a squarefree number.
 * @author Gregory Morse
 */
public class A259565 extends A259260 {

  /** Construct the sequence. */
  public A259565() {
    super(3, Predicates.SQUARE_FREE::is);
  }
}
