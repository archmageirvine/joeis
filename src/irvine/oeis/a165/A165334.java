package irvine.oeis.a165;

import irvine.oeis.FilterPositionSequence;

/**
 * A165334 Numbers that eventually reach the fixed point 371 under "x -&gt; sum of cubes of digits of x" (see A055012).
 * @author Gregory Morse
 */
public class A165334 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A165334() {
    super(1, 0, new A165330(), 371);
  }
}
