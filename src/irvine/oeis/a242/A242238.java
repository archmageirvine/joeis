package irvine.oeis.a242;

import irvine.oeis.WindowCoveringWordSequence;

/**
 * A242238 Number of length n+7+1 0..7 arrays with every value 0..7 appearing at least once in every consecutive 7+2 elements, and new values 0..7 introduced in order.
 * elements, and new values 0..7 introduced in order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A242238 extends WindowCoveringWordSequence {

  /** Construct the sequence. */
  public A242238() {
    super(1, 7);
  }
}
