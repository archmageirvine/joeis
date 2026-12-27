package irvine.oeis.a269;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a270.A270000;

/**
 * A269809 Numbers having harmonic fractility A270000(n) = 6.
 * @author Gregory Morse
 */
public class A269809 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A269809() {
    super(2, new A270000(), 6);
  }
}
