package irvine.oeis.a165;

import irvine.oeis.FilterPositionSequence;

/**
 * A165335 Numbers that eventually reach the fixed point 407 under "x -&gt; sum of cubes of digits of x" (see A055012).
 * @author Gregory Morse
 */
public class A165335 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A165335() {
    super(1, 0, new A165330(), 407);
  }
}
