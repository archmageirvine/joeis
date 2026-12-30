package irvine.oeis.a181;

import irvine.oeis.DifferenceSequence;

/**
 * A181774 First differences of A181103.
 * @author Gregory Morse
 */
public class A181774 extends DifferenceSequence {

  /** Construct the sequence. */
  public A181774() {
    super(1, new A181103());
  }
}
