package irvine.oeis.a251;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a098.A098550;

/**
 * A251553 Numbers k such that A098550(k) is a multiple of 3.
 * @author Gregory Morse
 */
public class A251553 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A251553() {
    super(1, 1, new A098550(), k -> k.mod(3) == 0);
  }
}
