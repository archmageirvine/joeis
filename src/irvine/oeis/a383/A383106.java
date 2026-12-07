package irvine.oeis.a383;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a382.A382883;

/**
 * A383106 Numbers k such that A382883(k) != 0.
 * @author Gregory Morse
 */
public class A383106 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383106() {
    super(1, 1, new A382883(), NONZERO);
  }
}
