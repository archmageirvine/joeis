package irvine.oeis.a112;

import irvine.oeis.DifferenceSequence;

/**
 * A112135 First differences of A112065.
 * @author Gregory Morse
 */
public class A112135 extends DifferenceSequence {

  /** Construct the sequence. */
  public A112135() {
    super(1, new A112065());
  }
}
