package irvine.oeis.a157;

import irvine.oeis.DifferenceSequence;

/**
 * A157076 First differences of A157041.
 * @author Gregory Morse
 */
public class A157076 extends DifferenceSequence {

  /** Construct the sequence. */
  public A157076() {
    super(1, new A157041());
  }
}
