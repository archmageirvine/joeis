package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ShiftedTripleGrid;

/**
 * A207578 Number of nX4 0..3 arrays avoiding the pattern z+1 z+1 z horizontally and z-1 z-1 z vertically.
 * @author Gregory Morse
 */
public class A207578 extends LambdaSequence {

  /** Construct the sequence. */
  public A207578() {
    super(1, new ShiftedTripleGrid(4, true).column(4));
  }
}
