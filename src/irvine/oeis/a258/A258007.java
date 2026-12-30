package irvine.oeis.a258;

import irvine.oeis.DifferenceSequence;

/**
 * A258007 First differences of A258203.
 * @author Gregory Morse
 */
public class A258007 extends DifferenceSequence {

  /** Construct the sequence. */
  public A258007() {
    super(1, new A258203());
  }
}
