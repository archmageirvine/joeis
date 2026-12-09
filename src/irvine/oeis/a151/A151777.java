package irvine.oeis.a151;

import irvine.oeis.DifferenceSequence;

/**
 * A151777 First differences of A151776.
 * @author Gregory Morse
 */
public class A151777 extends DifferenceSequence {

  /** Construct the sequence. */
  public A151777() {
    super(1, new A151776());
  }
}
