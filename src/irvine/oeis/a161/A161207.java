package irvine.oeis.a161;

import irvine.oeis.DifferenceSequence;

/**
 * A161207 First differences of A161206.
 * @author Gregory Morse
 */
public class A161207 extends DifferenceSequence {

  /** Construct the sequence. */
  public A161207() {
    super(1, new A161206());
  }
}
