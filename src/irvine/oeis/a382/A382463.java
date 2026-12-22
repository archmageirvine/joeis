package irvine.oeis.a382;

import irvine.oeis.DifferenceSequence;

/**
 * A382463 First differences of A382462.
 * @author Gregory Morse
 */
public class A382463 extends DifferenceSequence {

  /** Construct the sequence. */
  public A382463() {
    super(1, new A382462());
  }
}
