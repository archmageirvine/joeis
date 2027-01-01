package irvine.oeis.a262;

import irvine.oeis.DifferenceSequence;

/**
 * A262504 First differences of A262502.
 * @author Gregory Morse
 */
public class A262504 extends DifferenceSequence {

  /** Construct the sequence. */
  public A262504() {
    super(0, new A262502());
  }
}
