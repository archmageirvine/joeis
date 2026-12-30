package irvine.oeis.a258;

import irvine.oeis.DifferenceSequence;

/**
 * A258006 First differences of A258202.
 * @author Gregory Morse
 */
public class A258006 extends DifferenceSequence {

  /** Construct the sequence. */
  public A258006() {
    super(1, new A258202());
  }
}
