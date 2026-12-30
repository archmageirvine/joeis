package irvine.oeis.a293;

import irvine.oeis.DifferenceSequence;

/**
 * A293700 First differences of A293698.
 * @author Gregory Morse
 */
public class A293700 extends DifferenceSequence {

  /** Construct the sequence. */
  public A293700() {
    super(1, new A293698());
  }
}
