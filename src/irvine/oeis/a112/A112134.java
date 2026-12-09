package irvine.oeis.a112;

import irvine.oeis.DifferenceSequence;

/**
 * A112134 First differences of A112064.
 * @author Gregory Morse
 */
public class A112134 extends DifferenceSequence {

  /** Construct the sequence. */
  public A112134() {
    super(1, new A112064());
  }
}
