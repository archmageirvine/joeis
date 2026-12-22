package irvine.oeis.a225;

import irvine.oeis.a000.A000142;
import irvine.oeis.base.DigitHistogramPreperiod;

/**
 * A225666 Number of nonrepeating vectors in a counting procedure that starts with the digits of n!.
 * @author Gregory Morse
 */
public class A225666 extends DigitHistogramPreperiod {

  /** Construct the sequence. */
  public A225666() {
    super(new A000142(), 10);
  }
}
