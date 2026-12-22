package irvine.oeis.a276;

import irvine.oeis.base.DigitDifferenceSequence;

/**
 * A276070 Each digit of the absolute difference |a(n+1)-a(n)| is also a digit of a(n): lexicographic first such sequence with no repeated term.
 * @author Gregory Morse
 */
public class A276070 extends DigitDifferenceSequence {

  /** Construct the sequence. */
  public A276070() {
    super(Mode.SET);
  }
}
