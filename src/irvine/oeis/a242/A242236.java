package irvine.oeis.a242;

import irvine.oeis.WindowCoveringWordSequence;

/**
 * A242236 Number of length n+5+1 0..5 arrays with every value 0..5 appearing at least once in every consecutive 5+2 elements, and new values 0..5 introduced in order.
 * elements, and new values 0..5 introduced in order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A242236 extends WindowCoveringWordSequence {

  /** Construct the sequence. */
  public A242236() {
    super(1, 5);
  }
}
