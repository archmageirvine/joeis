package irvine.oeis.a192;

import irvine.oeis.DifferenceSequence;

/**
 * A192650 First differences of A192649.
 * @author Gregory Morse
 */
public class A192650 extends DifferenceSequence {

  /** Construct the sequence. */
  public A192650() {
    super(1, new A192649());
  }
}
