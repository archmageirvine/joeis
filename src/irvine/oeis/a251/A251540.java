package irvine.oeis.a251;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a098.A098548;

/**
 * A251540 Odd numbers k such that A098548(k) is not a multiple of 3.
 * @author Gregory Morse
 */
public class A251540 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A251540() {
    super(1, 1, new A098548(), (k, v) -> (k & 1) != 0 && v.mod(3) != 0);
  }
}
