package irvine.oeis.a165;

import irvine.oeis.FilterPositionSequence;

/**
 * A165333 Numbers that eventually reach the fixed point 370 under "x -&gt; sum of cubes of digits of x" (see A055012).
 * @author Gregory Morse
 */
public class A165333 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A165333() {
    super(1, 0, new A165330(), 370);
  }
}
