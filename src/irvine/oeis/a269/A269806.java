package irvine.oeis.a269;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a270.A270000;

/**
 * A269806 Numbers having harmonic fractility A270000(n) = 3.
 * @author Gregory Morse
 */
public class A269806 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A269806() {
    super(2, new A270000(), 3);
  }
}
