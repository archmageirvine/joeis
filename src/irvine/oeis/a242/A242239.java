package irvine.oeis.a242;

import irvine.oeis.WindowCoveringWordSequence;

/**
 * A242239 T(n,k)=Number of length n+k+1 0..k arrays with every value 0..k appearing at least once in every consecutive k+2 elements, and new values 0..k introduced in order.
 * consecutive k+2 elements, and new values 0..k introduced in order.
 * @author Gregory Morse
 */
public class A242239 extends WindowCoveringWordSequence {

  /** Construct the sequence. */
  public A242239() {
    super(1, 0);
  }
}
