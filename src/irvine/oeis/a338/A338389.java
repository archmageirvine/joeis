package irvine.oeis.a338;

import irvine.oeis.FilterPositionSequence;

/**
 * A338389 Numbers k such that there are exactly two biquadratefree powerful numbers (A338325) between k^2 and (k+1)^2.
 * (k+1)^2.
 * @author Gregory Morse
 */
public class A338389 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A338389() {
    super(1, 1, new A338326(), 2);
  }
}
