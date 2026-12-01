package irvine.oeis.a345;

import irvine.oeis.DifferenceSequence;

/**
 * A345996 First differences of A345995.
 * @author Gregory Morse
 */
public class A345996 extends DifferenceSequence {

  /** Construct the sequence. */
  public A345996() {
    super(1, new A345995());
  }
}
