package irvine.oeis.a209;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ShiftedTripleGrid;

/**
 * A209088 Number of nX4 0..3 arrays avoiding the pattern z z+1 z horizontally and z z-1 z vertically.
 * @author Gregory Morse
 */
public class A209088 extends LambdaSequence {

  /** Construct the sequence. */
  public A209088() {
    super(1, new ShiftedTripleGrid(4, false).column(4));
  }
}
