package irvine.oeis.a114;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a086.A086793;

/**
 * A114527 Numbers k such that A086793(k) is 1.
 * @author Gregory Morse
 */
public class A114527 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A114527() {
    super(1, 1, new A086793(), 1L);
  }
}
