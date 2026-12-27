package irvine.oeis.a269;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a270.A270000;

/**
 * A269808 Numbers having harmonic fractility A270000(n) = 5.
 * @author Gregory Morse
 */
public class A269808 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A269808() {
    super(2, new A270000(), 5);
  }
}
