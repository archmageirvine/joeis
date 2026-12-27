package irvine.oeis.a213;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a179.A179016;

/**
 * A213732 Positions of even numbers greater than zero in A179016.
 * @author Gregory Morse
 */
public class A213732 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A213732() {
    super(1, 0, new A179016(), k -> !k.isZero() && k.isEven());
  }
}
