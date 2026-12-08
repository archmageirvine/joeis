package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ShiftedTripleGrid;

/**
 * A207581 Number of nX7 0..3 arrays avoiding the pattern z+1 z+1 z horizontally and z-1 z-1 z vertically.
 * @author Gregory Morse
 */
public class A207581 extends LambdaSequence {

  /** Construct the sequence. */
  public A207581() {
    super(1, new ShiftedTripleGrid(4, true).column(7));
  }
}
