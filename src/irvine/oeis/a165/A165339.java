package irvine.oeis.a165;

import irvine.oeis.FilterPositionSequence;

/**
 * A165339 Numbers that eventually reach the cycle 919-1459 under "x -&gt; sum of cubes of digits of x" (see A055012).
 * @author Gregory Morse
 */
public class A165339 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A165339() {
    super(1, 0, new A165330(), v -> v.longValue() == 919 || v.longValue() == 1459);
  }
}
