package irvine.oeis.a329;

import irvine.oeis.FilterPositionSequence;

/**
 * A329203 Numbers k such that A329308(k) = 0.
 * @author Gregory Morse
 */
public class A329203 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A329203() {
    super(1, 1, new A329308(), 0);
  }
}
