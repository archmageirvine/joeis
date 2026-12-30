package irvine.oeis.a344;

import irvine.oeis.FilterPositionSequence;

/**
 * A344977 Numbers k for which A011772(k) exceeds A344878(k).
 * @author Gregory Morse
 */
public class A344977 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A344977() {
    super(1, 1, new A344976(), t -> t.signum() < 0);
  }
}
