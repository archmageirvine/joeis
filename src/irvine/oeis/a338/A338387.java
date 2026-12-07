package irvine.oeis.a338;

import irvine.oeis.FilterPositionSequence;

/**
 * A338387 Numbers k such that there are no biquadratefree powerful numbers (A338325) between k^2 and (k+1)^2.
 * @author Gregory Morse
 */
public class A338387 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A338387() {
    super(1, 1, new A338326(), 0);
  }
}
