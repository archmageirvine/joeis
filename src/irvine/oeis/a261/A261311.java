package irvine.oeis.a261;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a262.A262211;

/**
 * A261311 Fixed points of sequence A262211 which yields the minimum number of 12's such that n * [n; 12, ..., 12, n] = [x; ..., x] for some x; [...] being continued fractions.
 * @author Gregory Morse
 */
public class A261311 extends FixedPointPositionSequence {
  /** Construct the sequence. */
  public A261311() {
    super(1, new A262211(), 2);
  }
}
