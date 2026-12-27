package irvine.oeis.a165;

import irvine.oeis.FilterPositionSequence;

/**
 * A165337 Numbers that eventually reach the cycle 136-244 under "x -&gt; sum of cubes of digits of x" (see A055012).
 * @author Gregory Morse
 */
public class A165337 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A165337() {
    super(1, 0, new A165330(), v -> v.longValue() == 136 || v.longValue() == 244);
  }
}
