package irvine.oeis.a218;

import irvine.oeis.DifferenceSequence;

/**
 * A218775 First differences of A218773.
 * @author Gregory Morse
 */
public class A218775 extends DifferenceSequence {

  /** Construct the sequence. */
  public A218775() {
    super(1, new A218773());
  }
}
