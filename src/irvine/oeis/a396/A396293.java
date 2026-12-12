package irvine.oeis.a396;

import irvine.oeis.ComplementSequence;

/**
 * A396293 In Glinski's hexagonal chess, these are the cells in the hexagonal spiral that cannot be reached by a Glinski queen placed at cell 0.
 * @author Gregory Morse
 */
public class A396293 extends ComplementSequence {

  /** Construct the sequence. */
  public A396293() {
    super(0, new A396292());
  }
}
