package irvine.oeis.a344;

import irvine.oeis.FilterPositionSequence;

/**
 * A344979 Numbers k such that A011772(k) is equal to A344878(k).
 * @author Gregory Morse
 */
public class A344979 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A344979() {
    super(1, 1, new A344976(), 0);
  }
}
