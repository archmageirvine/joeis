package irvine.oeis.a399;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a008.A008479;

/**
 * A399320 Numbers k such that A008479(k) = 5.
 * @author Gregory Morse
 */
public class A399320 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A399320() {
    super(1, 1, new A008479(), 5);
  }
}
