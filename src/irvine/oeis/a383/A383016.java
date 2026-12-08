package irvine.oeis.a383;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a382.A382883;

/**
 * A383016 Numbers k such that A382883(k) = 1.
 * @author Gregory Morse
 */
public class A383016 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383016() {
    super(1, 1, new A382883(), 1);
  }
}
