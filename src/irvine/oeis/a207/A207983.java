package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ShiftedTripleGrid;

/**
 * A207983 Number of n X n 0..2 arrays avoiding the pattern z z+1 z horizontally and z z-1 z vertically.
 * @author Gregory Morse
 */
public class A207983 extends LambdaSequence {

  /** Construct the sequence. */
  public A207983() {
    super(1, new ShiftedTripleGrid(3, false)::square);
  }
}
