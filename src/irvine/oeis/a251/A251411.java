package irvine.oeis.a251;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a098.A098550;

/**
 * A251411 Numbers k such that A098550(k) = k.
 * @author Gregory Morse
 */
public class A251411 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A251411() {
    super(1, 1, new A098550(), FIXED_POINT);
  }
}
