package irvine.oeis.a343;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a085.A085942;

/**
 * A343452 Numbers k such that A085942(k) = 0.
 * @author Gregory Morse
 */
public class A343452 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A343452() {
    super(1, 0, new A085942(), 0);
  }
}
