package irvine.oeis.a251;

import irvine.oeis.DifferenceSequence;

/**
 * A251539 First differences of A251538.
 * @author Gregory Morse
 */
public class A251539 extends DifferenceSequence {

  /** Construct the sequence. */
  public A251539() {
    super(1, new A251538());
  }
}
