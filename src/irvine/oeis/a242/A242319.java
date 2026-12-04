package irvine.oeis.a242;

import irvine.oeis.WindowCoveringWordSequence;

/**
 * A242319 Number of length n+4+2 0..4 arrays with every value 0..4 appearing at least once in every consecutive 4+3 elements, and new values 0..4 introduced in order.
 * elements, and new values 0..4 introduced in order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A242319 extends WindowCoveringWordSequence {

  /** Construct the sequence. */
  public A242319() {
    super(2, 4);
  }
}
