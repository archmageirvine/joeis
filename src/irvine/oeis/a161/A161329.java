package irvine.oeis.a161;

import irvine.oeis.DifferenceSequence;

/**
 * A161329 First differences of A161328.
 * @author Gregory Morse
 */
public class A161329 extends DifferenceSequence {

  /** Construct the sequence. */
  public A161329() {
    super(1, new A161328());
  }
}
