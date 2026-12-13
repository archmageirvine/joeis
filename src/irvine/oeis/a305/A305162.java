package irvine.oeis.a305;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a127.A127417;

/**
 * A305162 Numbers k such that A127417(k) = 1.
 * @author Gregory Morse
 */
public class A305162 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A305162() {
    super(1, 1, new A127417(), 1L);
  }
}
