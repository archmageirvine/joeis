package irvine.oeis.a112;

import irvine.oeis.DifferenceSequence;

/**
 * A112137 First differences of A112067.
 * @author Gregory Morse
 */
public class A112137 extends DifferenceSequence {

  /** Construct the sequence. */
  public A112137() {
    super(1, new A112067());
  }
}
