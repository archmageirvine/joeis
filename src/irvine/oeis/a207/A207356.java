package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ShiftedTripleGrid;

/**
 * A207356 Number of nX6 0..2 arrays avoiding the pattern z+1 z+1 z horizontally and z-1 z-1 z vertically.
 * @author Gregory Morse
 */
public class A207356 extends LambdaSequence {

  /** Construct the sequence. */
  public A207356() {
    super(1, new ShiftedTripleGrid(3, true).column(6));
  }
}
