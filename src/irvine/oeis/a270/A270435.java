package irvine.oeis.a270;

import irvine.oeis.FilterPositionSequence;

/**
 * A270435 Positions of zeros in A270434; numbers n for which A270432(n) = A270433(n).
 * @author Gregory Morse
 */
public class A270435 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A270435() {
    super(1, 1, new A270434(), 0);
  }
}
