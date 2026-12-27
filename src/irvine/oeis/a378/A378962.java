package irvine.oeis.a378;

import irvine.oeis.DifferenceSequence;

/**
 * A378962 First differences of A378726.
 * @author Gregory Morse
 */
public class A378962 extends DifferenceSequence {

  /** Construct the sequence. */
  public A378962() {
    super(1, new A378726());
  }
}
