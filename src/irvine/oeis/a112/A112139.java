package irvine.oeis.a112;

import irvine.oeis.DifferenceSequence;

/**
 * A112139 First differences of A112069.
 * @author Gregory Morse
 */
public class A112139 extends DifferenceSequence {

  /** Construct the sequence. */
  public A112139() {
    super(1, new A112069());
  }
}
