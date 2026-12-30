package irvine.oeis.a293;

import irvine.oeis.DifferenceSequence;

/**
 * A293699 First differences of A293751.
 * @author Gregory Morse
 */
public class A293699 extends DifferenceSequence {

  /** Construct the sequence. */
  public A293699() {
    super(1, new A293751());
  }
}
