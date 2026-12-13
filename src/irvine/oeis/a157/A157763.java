package irvine.oeis.a157;

import irvine.oeis.DifferenceSequence;

/**
 * A157763 First differences of A157644.
 * @author Gregory Morse
 */
public class A157763 extends DifferenceSequence {

  /** Construct the sequence. */
  public A157763() {
    super(1, new A157644());
  }
}
