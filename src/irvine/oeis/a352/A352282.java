package irvine.oeis.a352;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a225.A225402;

/**
 * A352282 Indices k where A225402(k) = 0.
 * @author Gregory Morse
 */
public class A352282 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A352282() {
    super(1, 0, new A225402(), 0);
  }
}
