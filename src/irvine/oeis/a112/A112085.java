package irvine.oeis.a112;

import irvine.oeis.DifferenceSequence;

/**
 * A112085 First differences of A112055.
 * @author Gregory Morse
 */
public class A112085 extends DifferenceSequence {

  /** Construct the sequence. */
  public A112085() {
    super(1, new A112055());
  }
}
