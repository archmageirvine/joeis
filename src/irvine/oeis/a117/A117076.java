package irvine.oeis.a117;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.DecimalDigitParity;

/**
 * A117076 Prime numbers with more even digits than odd digits.
 * @author Gregory Morse
 */
public class A117076 extends FilterSequence {

  /** Construct the sequence. */
  public A117076() {
    super(1, new A000040(), p -> DecimalDigitParity.countDifference(p) < 0);
  }
}
