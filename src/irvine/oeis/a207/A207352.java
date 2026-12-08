package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ShiftedTripleGrid;

/**
 * A207352 Number of n X n 0..2 arrays avoiding the pattern z+1 z+1 z horizontally and z-1 z-1 z vertically.
 * @author Gregory Morse
 */
public class A207352 extends LambdaSequence {

  /** Construct the sequence. */
  public A207352() {
    super(1, new ShiftedTripleGrid(3, true)::square);
  }
}
