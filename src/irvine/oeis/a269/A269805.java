package irvine.oeis.a269;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a270.A270000;

/**
 * A269805 Numbers having harmonic fractility A270000(n) = 2.
 * @author Gregory Morse
 */
public class A269805 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A269805() {
    super(2, new A270000(), 2);
  }
}
