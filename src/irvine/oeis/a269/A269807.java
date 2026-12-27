package irvine.oeis.a269;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a270.A270000;

/**
 * A269807 Numbers having harmonic fractility A270000(n) = 4.
 * @author Gregory Morse
 */
public class A269807 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A269807() {
    super(2, new A270000(), 4);
  }
}
