package irvine.oeis.a131;

import irvine.oeis.FilterPositionSequence;

/**
 * A131854 Numbers m such that A131851(m) = 0.
 * @author Gregory Morse
 */
public class A131854 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A131854() {
    super(1, 0, new A131851(), (k, v) -> A131851.realIs(k, 0));
  }
}
