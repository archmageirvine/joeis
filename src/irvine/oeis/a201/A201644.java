package irvine.oeis.a201;

import irvine.oeis.EgyptianFractionSolutions;
import irvine.oeis.FiniteSequence;

/**
 * A201644 The first of the five known sets of nine distinct odd numbers the sum of whose reciprocals is 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A201644 extends FiniteSequence {

  // The solution discovered by Yamashita is last lexicographically.
  // A201646-A201649 give the other four in lexicographic order.
  protected A201644(final int index) {
    super(1, FINITE, EgyptianFractionSolutions.solutions(9, 1, true).get(index));
  }

  /** Construct the sequence. */
  public A201644() {
    this(4);
  }
}
