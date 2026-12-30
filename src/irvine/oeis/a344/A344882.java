package irvine.oeis.a344;

import irvine.oeis.FilterPositionSequence;

/**
 * A344882 Numbers k that have such a proper divisor d for which A011772(d) = A011772(k).
 * @author Gregory Morse
 */
public class A344882 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A344882() {
    super(1, 1, new A344880(), 0);
  }
}
