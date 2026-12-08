package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ShiftedTripleGrid;

/**
 * A207354 Number of n X 4 0..2 arrays avoiding the pattern z+1 z+1 z horizontally and z-1 z-1 z vertically.
 * @author Gregory Morse
 */
public class A207354 extends LambdaSequence {

  /** Construct the sequence. */
  public A207354() {
    super(1, new ShiftedTripleGrid(3, true).column(4));
  }
}
