package irvine.oeis.a131;

import irvine.oeis.FilterPositionSequence;

/**
 * A131861 Numbers m such that A131851(m) &gt; 0.
 * @author Gregory Morse
 */
public class A131861 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A131861() {
    super(1, 0, new A131851(), v -> v.signum() > 0);
  }
}
