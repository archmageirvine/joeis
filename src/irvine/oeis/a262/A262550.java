package irvine.oeis.a262;

import irvine.oeis.a000.A000010;
import irvine.oeis.base.DigitSequence;

/**
 * A262550 Read A000010 digit-by-digit.
 * @author Gregory Morse
 */
public class A262550 extends DigitSequence {

  /** Construct the sequence. */
  public A262550() {
    super(1, new A000010());
  }
}
