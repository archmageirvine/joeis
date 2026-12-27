package irvine.oeis.a279;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a196.A196564;

/**
 * A279766 Number of odd digits in the decimal expansions of integers 1 to n.
 * @author Gregory Morse
 */
public class A279766 extends PartialSumSequence {

  /** Construct the sequence. */
  public A279766() {
    super(0, new A196564());
  }
}
