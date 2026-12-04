package irvine.oeis.a338;

import irvine.oeis.FilterPositionSequence;

/**
 * A338392 Numbers k such that there are exactly five biquadratefree powerful numbers (A338325) between k^2 and (k+1)^2.
 * (k+1)^2.
 * @author Gregory Morse
 */
public class A338392 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A338392() {
    super(1, 1, new A338326(), 5);
  }
}
