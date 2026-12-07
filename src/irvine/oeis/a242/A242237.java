package irvine.oeis.a242;

import irvine.oeis.WindowCoveringWordSequence;

/**
 * A242237 Number of length n+6+1 0..6 arrays with every value 0..6 appearing at least once in every consecutive 6+2 elements, and new values 0..6 introduced in order.
 * elements, and new values 0..6 introduced in order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A242237 extends WindowCoveringWordSequence {

  /** Construct the sequence. */
  public A242237() {
    super(1, 6);
  }
}
