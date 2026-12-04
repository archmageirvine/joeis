package irvine.oeis.a242;

import irvine.oeis.WindowCoveringWordSequence;

/**
 * A242321 Number of length n+6+2 0..6 arrays with every value 0..6 appearing at least once in every consecutive 6+3 elements, and new values 0..6 introduced in order.
 * elements, and new values 0..6 introduced in order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A242321 extends WindowCoveringWordSequence {

  /** Construct the sequence. */
  public A242321() {
    super(2, 6);
  }
}
