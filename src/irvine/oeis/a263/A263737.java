package irvine.oeis.a263;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000161;

/**
 * A263737 Nonnegative integers that are the difference of two squares but not the sum of two squares.
 * @author Gregory Morse
 */
public class A263737 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A263737() {
    super(1, 0, new A000161(), (n, v) -> (n & 3) != 2 && v.isZero());
  }
}
