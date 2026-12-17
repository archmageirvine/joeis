package irvine.oeis.a192;

import irvine.oeis.DifferenceSequence;

/**
 * A192646 First differences of A192645.
 * @author Gregory Morse
 */
public class A192646 extends DifferenceSequence {

  /** Construct the sequence. */
  public A192646() {
    super(1, new A192645());
  }
}
