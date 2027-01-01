package irvine.oeis.a249;

import irvine.oeis.DifferenceSequence;

/**
 * A249029 First differences of A249129.
 * @author Gregory Morse
 */
public class A249029 extends DifferenceSequence {

  /** Construct the sequence. */
  public A249029() {
    super(0, new A249129());
  }
}
