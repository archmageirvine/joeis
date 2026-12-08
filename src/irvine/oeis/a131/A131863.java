package irvine.oeis.a131;

import irvine.oeis.FilterPositionSequence;

/**
 * A131863 Numbers m such that A131851(m) &lt; 0.
 * @author Gregory Morse
 */
public class A131863 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A131863() {
    super(1, 0, new A131851(), v -> v.signum() < 0);
  }
}
