package irvine.oeis.a269;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a270.A270000;

/**
 * A269804 Numbers having harmonic fractility 1, cf. A270000.
 * @author Gregory Morse
 */
public class A269804 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A269804() {
    super(2, new A270000(), 1);
  }
}
