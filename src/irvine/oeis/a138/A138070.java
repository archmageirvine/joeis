package irvine.oeis.a138;

import irvine.oeis.a135.A135697;
import irvine.oeis.base.DigitSequence;

/**
 * A138070 Triangle read by rows: row n lists the successive digits of A135697(n), the palindromic number formed from the reflected decimal expansion of Pi.
 * @author Gregory Morse
 */
public class A138070 extends DigitSequence {

  /** Construct the sequence. */
  public A138070() {
    super(1, new A135697());
  }
}
