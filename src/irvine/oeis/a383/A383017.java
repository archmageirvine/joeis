package irvine.oeis.a383;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a382.A382883;

/**
 * A383017 Numbers k such that A382883(k) = -1.
 * @author Gregory Morse
 */
public class A383017 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383017() {
    super(1, 1, new A382883(), -1);
  }
}
