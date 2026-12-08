package irvine.oeis.a131;

import irvine.oeis.FilterPositionSequence;

/**
 * A131859 Numbers m such that A131851(m) = 1.
 * @author Gregory Morse
 */
public class A131859 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A131859() {
    super(1, 0, new A131851(), (k, v) -> k > 0 && A131851.realIs(k, 1));
  }
}
