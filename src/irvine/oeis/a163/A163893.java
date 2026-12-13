package irvine.oeis.a163;

import irvine.oeis.DifferenceSequence;

/**
 * A163893 First differences of A163891.
 * @author Gregory Morse
 */
public class A163893 extends DifferenceSequence {

  /** Construct the sequence. */
  public A163893() {
    super(0, new A163891());
  }
}
