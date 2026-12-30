package irvine.oeis.a353;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a225.A225401;

/**
 * A353003 Indices k where A225401(k) = 0.
 * @author Gregory Morse
 */
public class A353003 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A353003() {
    super(1, 0, new A225401(), 0);
  }
}
