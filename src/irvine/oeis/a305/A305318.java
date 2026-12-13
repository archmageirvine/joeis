package irvine.oeis.a305;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a071.A071866;

/**
 * A305318 Numbers k such that A071866(k)=3.
 * @author Gregory Morse
 */
public class A305318 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A305318() {
    super(1, 1, new A071866(), 3L);
  }
}
