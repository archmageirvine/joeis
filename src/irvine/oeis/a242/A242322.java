package irvine.oeis.a242;

import irvine.oeis.WindowCoveringWordSequence;

/**
 * A242322 T(n,k)=Number of length n+k+2 0..k arrays with every value 0..k appearing at least once in every consecutive k+3 elements, and new values 0..k introduced in order.
 * consecutive k+3 elements, and new values 0..k introduced in order.
 * @author Gregory Morse
 */
public class A242322 extends WindowCoveringWordSequence {

  /** Construct the sequence. */
  public A242322() {
    super(2, 0);
  }
}
