package irvine.oeis.a343;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a342.A342585;

/**
 * A343880 Positions of 0's in A342585.
 * @author Gregory Morse
 */
public class A343880 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A343880() {
    super(1, 1, new A342585(), 0);
  }
}
