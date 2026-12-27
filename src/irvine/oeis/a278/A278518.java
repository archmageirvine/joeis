package irvine.oeis.a278;

import irvine.oeis.DifferenceSequence;

/**
 * A278518 First differences of A278517; run lengths in A260731.
 * @author Gregory Morse
 */
public class A278518 extends DifferenceSequence {

  /** Construct the sequence. */
  public A278518() {
    super(0, new A278517());
  }
}
