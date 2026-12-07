package irvine.oeis.a242;

import irvine.oeis.WindowCoveringWordSequence;

/**
 * A242320 Number of length n+5+2 0..5 arrays with every value 0..5 appearing at least once in every consecutive 5+3 elements, and new values 0..5 introduced in order.
 * elements, and new values 0..5 introduced in order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A242320 extends WindowCoveringWordSequence {

  /** Construct the sequence. */
  public A242320() {
    super(2, 5);
  }
}
