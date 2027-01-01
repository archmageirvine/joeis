package irvine.oeis.a258;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A258768 Fixed points in A258767.
 * @author Gregory Morse
 */
public class A258768 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A258768() {
    super(1, new A258767());
  }
}
