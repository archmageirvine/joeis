package irvine.oeis.a242;

import irvine.oeis.WindowCoveringWordSequence;

/**
 * A242318 Number of length n+3+2 0..3 arrays with every value 0..3 appearing at least once in every consecutive 3+3 elements, and new values 0..3 introduced in order.
 * elements, and new values 0..3 introduced in order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A242318 extends WindowCoveringWordSequence {

  /** Construct the sequence. */
  public A242318() {
    super(2, 3);
  }
}
