package irvine.oeis.a175;

import irvine.oeis.DifferenceSequence;

/**
 * A175668 First differences of A175648.
 * @author Gregory Morse
 */
public class A175668 extends DifferenceSequence {

  /** Construct the sequence. */
  public A175668() {
    super(1, new A175648());
  }
}
