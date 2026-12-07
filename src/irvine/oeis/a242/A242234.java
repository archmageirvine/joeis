package irvine.oeis.a242;

import irvine.oeis.WindowCoveringWordSequence;

/**
 * A242234 Number of length n+3+1 0..3 arrays with every value 0..3 appearing at least once in every consecutive 3+2 elements, and new values 0..3 introduced in order.
 * elements, and new values 0..3 introduced in order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A242234 extends WindowCoveringWordSequence {

  /** Construct the sequence. */
  public A242234() {
    super(1, 3);
  }
}
