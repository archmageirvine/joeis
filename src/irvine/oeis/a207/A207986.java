package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ShiftedTripleGrid;

/**
 * A207986 Number of nX5 0..2 arrays avoiding the pattern z z+1 z horizontally and z z-1 z vertically.
 * @author Gregory Morse
 */
public class A207986 extends LambdaSequence {

  /** Construct the sequence. */
  public A207986() {
    super(1, new ShiftedTripleGrid(3, false).column(5));
  }
}
