package irvine.oeis.a391;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A391579 Fixed points of A391573.
 * @author Gregory Morse
 */
public class A391579 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A391579() {
    super(1, new A391573(), 1);
  }
}
